package server;

import BuySell.*;
import Samples.Player;
import Helper.Login;
import Helper.SocketWrapper;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class ReadThreadServer implements Runnable{
    private final Thread thr;
    private final SocketWrapper socketWrapper;
    public HashMap<String, String> userMap;
    public List<SocketWrapper> clientList;

    public ReadThreadServer(HashMap<String, String> map, SocketWrapper socketWrapper, List<SocketWrapper> cList) {
        this.userMap = map;
        this.socketWrapper = socketWrapper;
        this.clientList=cList;
        this.thr = new Thread(this);
        thr.start();
    }

    public void run() {
        try {
            while (true) {
                Object o = socketWrapper.read();
                if (o != null) {
                    if (o instanceof Login) {
                        Login loginDTO = (Login) o;
                        String password = userMap.get(loginDTO.getUserName());
                        loginDTO.setStatus(loginDTO.getPassword().equals(password));
                        socketWrapper.write(loginDTO);
                    }

                    if(o instanceof GetPlayer){
                        new Thread(()-> {
                            String s = ((GetPlayer) o).getName();
                            List<Player> ClubPlayerList = new ArrayList<>();
                            List<Player> ClubMarketList = new ArrayList<>();
                            for (Player p : Server.getPlayerList()) {
                                //System.out.println(p);
                                if (p.getClub().equalsIgnoreCase(s)) {
                                    ClubPlayerList.add(p);
                                }
                            }

                            for(Player p: Server.getMarketList()){
                                if(!(p.getClub().equalsIgnoreCase(s))){
                                    ClubMarketList.add(p);
                                }
                            }

                            GetPlayerResponse getPlayerList = new GetPlayerResponse();
                            getPlayerList.setPlayerList(ClubPlayerList);
                            getPlayerList.setMarketList(ClubMarketList);

                            try {
                                socketWrapper.write(getPlayerList);
                            } catch (IOException e) {
                                e.printStackTrace();
                            }
                        }).start();
                    }

                    if(o instanceof SellPlayer){
                        new Thread(()-> {
                            Player p = ((SellPlayer) o).getPlayer();
                            List<Player> ClubPlayerList=((SellPlayer) o).getPlayerList();
                            String club=((SellPlayer) o).getName();
                            List<Player> playerList=Server.getPlayerList();
                            for(Player pl: playerList){
                                if(pl.getName().equalsIgnoreCase(p.getName())){
                                    playerList.remove(pl);
                                    break;
                                }
                            }
                            Server.setPlayerList(playerList);
                            List<Player> MarketList = Server.getMarketList();
                            MarketList.add(p);
                            Server.setMarketList(MarketList);

                            SellPlayerResponse getSellList = new SellPlayerResponse();
                            getSellList.setPlayerList(ClubPlayerList);
                            getSellList.setMarketList(MarketList);

                            try {
                                for(SocketWrapper n: clientList){
                                    n.write(getSellList);
                                }
                            } catch (IOException e) {
                                e.printStackTrace();
                            }
                        }).start();
                    }

                    if(o instanceof BuyPlayer){
                        new Thread(()-> {
                            Player p = ((BuyPlayer) o).getPlayer();
                            List<Player> ClubPlayerList=((BuyPlayer) o).getPlayerList();
                            List<Player> playerList=Server.getPlayerList();
                            for(Player pl: playerList){
                                if(pl.getName().equalsIgnoreCase(p.getName())){
                                    playerList.remove(pl);
                                    break;
                                }
                            }
                            playerList.add(p);
                            Server.setPlayerList(playerList);
                            //String club=((SellPlayer) o).getName();
                            List<Player> MarketList = Server.getMarketList();
                            for(Player pl: MarketList){
                                if(pl.getName().equalsIgnoreCase(p.getName())){
                                    MarketList.remove(pl);
                                    break;
                                }
                            }
                            Server.setMarketList(MarketList);

                            BuyPlayerResponse getBuyList = new BuyPlayerResponse();
                            getBuyList.setPlayerList(ClubPlayerList);
                            getBuyList.setMarketList(MarketList);

                            try {
                                for(SocketWrapper n: clientList){
                                    n.write(getBuyList);
                                }
                            } catch (IOException e) {
                                e.printStackTrace();
                            }
                        }).start();
                    }
                }
            }
        } catch (Exception e) {
            System.out.println(e);
        } finally {
            try {
                socketWrapper.closeConnection();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}
