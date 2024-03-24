/*
 * Pixel Dungeon
 * Copyright (C) 2012-2015 Oleg Dolya
 *
 * Shattered Pixel Dungeon
 * Copyright (C) 2014-2024 Evan Debenham
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>
 */

package com.shatteredpixel.shatteredpixeldungeon.windows;

import com.shatteredpixel.shatteredpixeldungeon.Chrome;
import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.shatteredpixel.shatteredpixeldungeon.Statistics;
import com.shatteredpixel.shatteredpixeldungeon.actors.Actor;
import com.shatteredpixel.shatteredpixeldungeon.items.Ankh;
import com.shatteredpixel.shatteredpixeldungeon.items.Gold;
import com.shatteredpixel.shatteredpixeldungeon.items.Item;
import com.shatteredpixel.shatteredpixeldungeon.items.bags.Bag;
import com.shatteredpixel.shatteredpixeldungeon.messages.Messages;
import com.shatteredpixel.shatteredpixeldungeon.scenes.GameScene;
import com.shatteredpixel.shatteredpixeldungeon.scenes.InterlevelScene;
import com.shatteredpixel.shatteredpixeldungeon.scenes.PixelScene;
import com.shatteredpixel.shatteredpixeldungeon.sprites.ItemSprite;
import com.shatteredpixel.shatteredpixeldungeon.ui.*;
import com.watabou.noosa.Game;

import static com.shatteredpixel.shatteredpixeldungeon.Dungeon.freeResurrectCost;
import static com.shatteredpixel.shatteredpixeldungeon.Dungeon.hero;

public class WndFreeResurrect extends Window {

	private static final int WIDTH		= 120;
	private static final int BTN_HEIGHT	= 20;
	private static final float GAP		= 2;
	private static final float BTN_GAP  = 10;

//	private static final int BTN_SIZE	= 36;

	public static Object instance;

//	private ItemButton btnItem1;
//	private ItemButton btnItem2;
//	private ItemButton btnPressed;

	StyledButton btnContinue, btnQuit;

	public WndFreeResurrect(Object cause) {
		
		super();
		
		instance = this;
		
		IconTitle titlebar = new IconTitle();
		titlebar.icon( new ItemSprite( new Gold().image(), null) );
		titlebar.label( Messages.titleCase(Messages.get(this, "title")) );
		titlebar.setRect( 0, 0, WIDTH, 0 );
		add( titlebar );
		
		RenderedTextBlock message = PixelScene.renderTextBlock(Messages.get(this, "message", freeResurrectCost), 6 );
		message.maxWidth(WIDTH);
		message.setPos(0, titlebar.bottom() + GAP);
		add( message );
		
		btnContinue = new StyledButton(Chrome.Type.RED_BUTTON, Messages.get(this, "confirm", freeResurrectCost) ) {
			@Override
			protected void onClick() {
				hide();
				Statistics.ankhsUsed++;
				InterlevelScene.mode = InterlevelScene.Mode.FREE_RESURRECT;
				Game.switchScene( InterlevelScene.class );
			}
		};
		btnContinue.setRect( 0, message.bottom() + BTN_GAP, (WIDTH/2)-(BTN_GAP/2), BTN_HEIGHT );
		add( btnContinue );

		btnQuit = new StyledButton(Chrome.Type.GREY_BUTTON, Messages.get(this, "quit") ) {
			@Override
			protected void onClick() {
				hide();
				hero.giveUpFreeResurrection(cause);
			}
		};
		btnQuit.setRect( WIDTH - (WIDTH/2) + (BTN_GAP/2), message.bottom() + BTN_GAP, (WIDTH/2)-(BTN_GAP/2), BTN_HEIGHT );
		add( btnQuit );

		resize( WIDTH, (int)btnQuit.bottom() );
	}
	
	@Override
	public void destroy() {
		super.destroy();
		instance = null;
	}
	
	@Override
	public void onBackPressed() {
	}
}
