

import java.awt.*;

public class Store {
	public static int shopWidth = 8;
	public static int buttonSize = 52;
	public static int cellSpace = 2;
	public static int awayFromRoom = 29; // oyun ekranı ile slot arasındaki boşluk
	public static int iconSize = 20; // image ların boyutu
	public static int iconSpace = 6; // kalp ,coin ve yanlarındaki yazı arasındaki boşluk
	public static int iconTextY = 15;
	public static int itemIn = 4;   // kulelerin cell içindeki boyutu
	public static int heldID = -1;
	public static int realID = -1;
	public static int[] buttonID = {Value.airTowerLaser, Value.airTowerLaser2 ,Value.airTowerLaser3 ,Value.airAir ,Value.airAir ,Value.airAir ,Value.airAir ,Value.airTrashCan  };  //shop için yerler
	public static int[] buttonPrice = {10,30,75,0,0,0,0,0};
	
	
	
	public Rectangle[] button = new Rectangle[shopWidth]; // store un sayısı
	public Rectangle buttonHealth ;
	public Rectangle buttonCoins ;
	
	
	public boolean holdsItem = false ;
	
	private Room room;
	private GameStats gameStats; // Observer Pattern - subject
	private Point mse = new Point(); // mouse position
	
	public Store(Room room, GameStats gameStats) {
		this.room = room;
		this.gameStats = gameStats;
		define();
	}
	
	public void setMousePoint(Point point) {
		this.mse = point;
	}
	
	
	public void click(int mouseButton) {
		     if(mouseButton == 1) {
		    	   for(int i = 0;i<button.length;i++) {
		    		    if(button[i].contains(mse)) {
		    		    	 if(buttonID[i] != Value.airAir) {
		    		    	 if(buttonID[i] ==Value.airTrashCan) { //eldeki itemi silmek için
		    		    	holdsItem = false;
		    		        
		    		    }
		    		    	 else {
		    		    	 heldID = buttonID[i];
		    		    	 realID = i;
			    		        holdsItem = true;
			    		        
		    		    }
		    		    	 
		    		    	 
		    		    } 
		    		    }
		    	   }
		    	   
		    	   
		    	   if(holdsItem) { // marketten kuleyi alabiliyor musun ona bakıyor, alıyosa parandan düşüyor
		    		        if(gameStats.getCoins() >=buttonPrice[realID]) {
		    		        	for(int y= 0 ;y<room.block.length;y++) {
		    		        	    for(int x = 0 ;x<room.block[0].length;x++) {
		    		        	    	 if(room.block[y][x].contains(mse)) {
		    		        	    		  if(room.block[y][x].groundID != Value.groundRoad && room.block[y][x].airID == Value.airAir) {
		    		        	    			          if(gameStats.spendCoins(buttonPrice[realID])) {
		    		        	    			              room.block[y][x].airID = heldID;
		    		        	    			          }
		    		        	    			    
		    		        	    			  
		    		        	    			  
		    		        	    			  
		    		        	    		  }
		    		        	    		 
		    		        	    		 
		    		        	    	 }
		    		        	    }
		    		        	}
		    		        }
		    	   }
		    	   
		    	   
		     }
	}
	
	
	
	
	
	
	public void define() { // shop un konumu
		for(int i=0;i<button.length;i++) {
			button[i] = new Rectangle((Screen.myWidth/2) - ((shopWidth*(buttonSize+cellSpace))/2) + ((buttonSize+cellSpace)*i), (room.block[room.worldHeight-1][0].y) +room.blockSize + awayFromRoom, buttonSize, buttonSize);
		}
		
		buttonHealth = new Rectangle(room.block[0][0].x-1, button[0].y, iconSize,iconSize);
		buttonCoins = new Rectangle(room.block[0][0].x-1, button[0].y + button[0].height-iconSize, iconSize,iconSize);
		
		
	}
	
	public void draw(Graphics g) {
		for(int i=0;i<button.length;i++) {
			
				if(button[i].contains(mse)) {
					
					g.setColor(new Color(51,204,255,100));  //  shoptaki slotların highlights 
					g.fillRect(button[i].x, button[i].y, button[i].width, button[i].height); // içini dolduruyor
					
				}
			
			
			
			
		  g.drawImage(Screen.tileset_res[0] ,button[i].x,  button[i].y, button[i].width, button[i].height,null); // store daki slotların çizilmesi
			 if(buttonID[i] != Value.airAir)   g.drawImage(Screen.tileset_air[buttonID[i]],button[i].x + itemIn,  button[i].y+ itemIn, button[i].width- (itemIn*2), button[i].height-(itemIn*2),null);// air içindeki image ların çizilmesi
			if(buttonPrice[i]> 0) {
				
				g.setColor(new Color(255,255,255));
				g.setFont(new Font("Courier New", Font.BOLD, 14));
				g.drawString("$"+	buttonPrice[i] ,button[i].x + itemIn,  button[i].y+ itemIn+10);
			}
			
		}
		
		g.drawImage(Screen.tileset_res[1], buttonHealth.x, buttonHealth.y, buttonHealth.width, buttonHealth.height,null);//kalp resmini koyuyor
		g.drawImage(Screen.tileset_res[2], buttonCoins.x, buttonCoins.y, buttonCoins.width, buttonCoins.height,null);//coin resmini koyuyor
		g.setFont(new Font("Corier New", Font.BOLD,14));
		g.setColor(new Color(255,255,255));
		g.drawString(""+ gameStats.getHealth(), buttonHealth.x + buttonHealth.width + iconSpace, buttonHealth.y + iconTextY);//kac canımız kaldığını kalbin yanına yazıyor
		
		g.drawString(""+ gameStats.getCoins(), buttonCoins.x + buttonCoins.width + iconSpace, buttonCoins.y + iconTextY); //kac coin kaldığını coinin yanına yazıyor
		
		
		g.drawString("Killed = "+ gameStats.getKilled(), 570,460); // killed / show
		g.drawString("Kills to win = "+ (gameStats.getKillsToWin()-gameStats.getKilled()), 570,490);
		
		
		if(holdsItem) {// store dan elimize aldığımız kule vs. mouseda çiziyor(durmasını sağlıyor)
			g.drawImage(Screen.tileset_air[heldID], mse.x - ((button[0].width- (itemIn*2) )/2) + itemIn, mse.y -((button[0].width- (itemIn*2) )/2)+ itemIn, button[0].width- (itemIn*2), button[0].height-(itemIn*2),null);
		}
		
		
	}
}
