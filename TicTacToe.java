// Dev: Melvin Edewor
// ©VoidCodes 23rd February 2026

import java.util.Arrays;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
    TicTacToe o = new TicTacToe();
    o.render();
  }
}

/*
Acronym identifiers meaning:
* win_comb - win combinations
* hslot - horizontal slot
* vslot - vertical slot
* alot - all slot
* nslot - total alot
* hrs1 - horizontal slot row 1
* hrs2 - horizontal slot row 2
* hsr3 - horizontal slot row 3
* vrs1 - vertical slot row 1
* vrs2 - vertical slot row 2
* vrs3 - vertical slot row 3
* wcr1 - win combination row 1
* wcr2 - win combination row 2
* wcr3 - win combination row 3
* wcc1 - win combination column 1
* wcc2 - win combination column 2
* wcc3 - win combination column 3
* wcd1 - win combination diagonal 1
* wcd2 - win combination diagonal 2
* ps1 - player 1 slot
* ps2 - player 2 slot
* ps - player slot
* pl - player
* p1 - player 1
* p2 - player 2
* p - player
* vline - vertical line (board)
* hline - horizontal line (board)
* bline - break line
* err_msg - error message
* cls_uc - clear screen unicode
* np1 - number of player 1 slot
* np2 - number of player 2 slot
* ch - choice
*/

class TicTacToe {
  
  // variable declaration
  ArrayList<ArrayList<String>> win_comb = new ArrayList<>();
  ArrayList<ArrayList<String>> slot = new ArrayList<>();
  ArrayList<ArrayList<String>> hslot = new ArrayList<>();
  ArrayList<ArrayList<String>> vslot = new ArrayList<>();
  ArrayList<String> aslot = new ArrayList<>();
  ArrayList<String> hsr1 = new ArrayList<>();
  ArrayList<String> hsr2 = new ArrayList<>();
  ArrayList<String> hsr3 = new ArrayList<>();
  ArrayList<String> vsr1 = new ArrayList<>();
  ArrayList<String> vsr2 = new ArrayList<>();
  ArrayList<String> vsr3 = new ArrayList<>();
  ArrayList<String> wcr1 = new ArrayList<>();
  ArrayList<String> wcr2 = new ArrayList<>();
  ArrayList<String> wcr3 = new ArrayList<>();
  ArrayList<String> wcc1 = new ArrayList<>();
  ArrayList<String> wcc2 = new ArrayList<>();
  ArrayList<String> wcc3 = new ArrayList<>();
  ArrayList<String> wcd1 = new ArrayList<>();
  ArrayList<String> wcd2 = new ArrayList<>();
  ArrayList<String> ps1 = new ArrayList<>();
  ArrayList<String> ps2 = new ArrayList<>();
  ArrayList<String> ps = new ArrayList<>();
  ArrayList<String> player = new ArrayList<>();
  String p, p1, p2, pl, vline, hline, game_title, err_msg, cls_uc, bline;
  int mode, flips, nslot, np1, np2;
  char ch;
  
  TicTacToe() {
    
    // assign variables
    game_title = "Tic Tac Toe";
    err_msg = "invalid slot";
    cls_uc = "\033[H\033[2J";
    p1 = "x";
    p2 = "o";
    ch = 'v';
    bline = "\n";
    vline = "|";
    hline = bline + "--------" + bline;
    np1 = 0;
    np2 = 0;
    mode = 0;
    flips = 0;
    nslot = 9;
    
    // initialize players
    player.add("Player 1");
    player.add("Player 2");
    
    // initialize general slots
    aslot.add("a1");
    aslot.add("a2");
    aslot.add("a3");
    aslot.add("b1");
    aslot.add("b2");
    aslot.add("b3");
    aslot.add("c1");
    aslot.add("c2");
    aslot.add("c3");
    
    // assign horizontal slots
    for(int a = 0; a < aslot.size(); a++) {
    	String slot = aslot.get(a);
    	if(a < 3) {
    		hsr1.add(slot);
    	} else if(a > 2 && a < 6) {
    		hsr2.add(slot);
    	} else {
    		hsr3.add(slot);
    	}
    }
    
    // initialize horizontal slots
    hslot.add(hsr1);
    hslot.add(hsr2);
    hslot.add(hsr3);
    
    // assign vertical slots
   for(int a = 0; a < aslot.size(); a++) {
    	String slot = aslot.get(a);
    	if(a == 0 || a == 3 || a == 6) {
    		vsr1.add(slot);
    	} else if(a == 1 || a == 4 || a == 7) {
    		vsr2.add(slot);
    	} else {
    		vsr3.add(slot);
    	}
    }
    
    // initialize vertical slots
    vslot.add(vsr1);
    vslot.add(vsr2);
    vslot.add(vsr3);
    
    // assign win combination by row
    for(int a = 0; a < aslot.size(); a++) {
    	String slot = aslot.get(a);
    	if(a < 3) {
    		wcr1.add(slot);
    	} else if(a > 2 && a < 6) {
    		wcr2.add(slot);
    	} else {
    		wcr3.add(slot);
    	}
    }
    
    // assign win combination by column
    for(int a = 0; a < aslot.size(); a++) {
    	String slot = aslot.get(a);
    	if(a == 0 || a == 3 || a == 6) {
    		wcc1.add(slot);
    	} else if(a == 1 || a == 4 || a == 7) {
    		wcc2.add(slot);
    	} else {
    		wcc3.add(slot);
    	}
    }
    
    // assign win combination by diagonal
    for(int a = 0; a < aslot.size(); a++) {
    	String slot = aslot.get(a);
    	if(a == 0 || a == 4 || a == 8) {
    		wcd1.add(slot);
    	} else {
    		wcd2.add(slot);
    	}
    }
    
    // initialize win combinations
    win_comb.add(wcr1);
    win_comb.add(wcr2);
    win_comb.add(wcr3);
    win_comb.add(wcc1);
    win_comb.add(wcc2);
    win_comb.add(wcc3);
    win_comb.add(wcd1);
    win_comb.add(wcd2);
    
    // set slot type (horizontal/vertical)
    if(ch == 'h') {
      slot = hslot;
    } else if(ch == 'v') {
      slot = vslot;
    } else {
      System.out.println(err_msg);
      System.exit(0);
    }
    
  }
  
  // display game on screen
  void render() {
    flips++;
    
    // swap players
    if(mode == 0) {
      p = p1;
      pl = player.get(0);
    } else if(mode == 1) {
      p = p2;
      pl = player.get(1);
    }
    
    System.out.println(game_title);
    
    for(int a = 0; a < slot.size(); a++) {
    	for(int b = 0; b < slot.size(); b++) {
    		System.out.print(slot.get(a).get(b));
    		if(b < 2) {
    			System.out.print(vline);
    		} else {
    			break;
    		}
    	}
    	if(a < 2) {
  	 	 System.out.print(hline);
    	} else {
    		break;
    	}   	
    }
    
    System.out.print(bline);
    System.out.print(pl + " Enter slot: ");
    
    valid_slot(p);
  }
  
  // check input if valid
  void valid_slot(String p) {
    Scanner i = new Scanner(System.in);
    String _slot;
    ArrayList<Integer> pt = new ArrayList<>();
    _slot = i.next();
    ps.add(_slot);
    i.close();
    if(mode == 0) {
    	np1++;
    	ps1.add(_slot);
    } else if(mode == 1) {
    	np2++;
    	ps2.add(_slot);
    }
    
    // input validation
    if(aslot.contains(_slot)) {
      pt = get_slot_pt(_slot);
      if(ps.size() < 9) {
      	check_win();
      } else {
      	System.out.println("draw...");
      	System.exit(0);
      }
      update(pt, p);
    } else {
      System.out.println(err_msg);
      System.exit(0);
    }
  }
  
  // check gameplay for winner
  void check_win() {
  	ArrayList<String> _ps = new ArrayList<>();
  	int count;
  	count = 0;
  	if(mode == 0) {
  		_ps = ps1;
  	} else if(mode == 1) {
  		_ps = ps2;
  	}
  	if(ps.size() >= 5) {
  		if(ps1.size() >= 3 || ps2.size() >= 3) {
  			for(int a = 0; a < win_comb.size(); a++) {
  				for(int b = 0; b < 3; b++) {
  					if(_ps.contains(win_comb.get(a).get(b))) {
  						count++;
  					}
  				}
  				if(count == 3) {
  					System.out.println(pl + " wins...");
  					System.exit(0);
  				}
  				count = 0;
  			}
  		}
  	}
  }
  
  // update /w input
  void update(ArrayList<Integer> pt, String p) {
    int x, y;
    x = pt.get(0);
    y = pt.get(1);
    
    slot.get(x).set(y, p);
    
    if(mode == 0) {
    	mode++;
    } else if(mode == 1) {
    	mode--;
    }
    
    System.out.print(cls_uc);
    
    if(flips == nslot){
    	System.exit(0);
    }
    
    render();

  }
  
  // get input slot index
  ArrayList<Integer> get_slot_pt(String _slot) {
    ArrayList<Integer> pt = new ArrayList<>();
    int x, y;
    for(x = 0; x < slot.size(); x++) {
      if(slot.get(x).contains(_slot)) {
        pt.add(x);
        break;
      }
    }
    y = slot.get(x).indexOf(_slot);
    pt.add(y);
    return pt;
  }
}