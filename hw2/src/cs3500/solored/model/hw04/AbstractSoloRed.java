package cs3500.solored.model.hw04;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;

import cs3500.solored.model.hw02.CardColor;
import cs3500.solored.model.hw02.GameCard;
import cs3500.solored.model.hw02.RedGameModel;
import static cs3500.solored.model.hw02.GameCard.getTopCardOfDeck;

/**
 * Represents the abstracted state and behaviours shared among solo red game models.
 */
public abstract class AbstractSoloRed implements RedGameModel<GameCard> {
  protected List<GameCard> deck;
  protected List<List<GameCard>> palettes;
  protected List<GameCard> hand;
  protected Integer handSize;
  protected GameCard canvas;
  protected boolean gameHasStarted;
  protected boolean gameIsOver;
  protected Random random;
  protected boolean cardPlayedThisTurn;
  protected boolean gameLost;

  /**
   * Abstracted constructor for solo red models which initilizes of shared fields.
   */
  public AbstractSoloRed() {
    this.deck = new ArrayList<>();
    this.palettes = new ArrayList<>();
    this.hand = new ArrayList<>();
    this.canvas = null;
    this.gameHasStarted = false;
    this.gameIsOver = false;
    this.gameLost = false;
  }

  @Override
  public abstract void drawForHand();

  @Override
  public void playToPalette(int paletteIdx, int cardIdxInHand) {
    if (!gameHasStarted || gameIsOver) {
      throw new IllegalStateException("Game is not currently playing");
    }
    if (paletteIdx < 0 || paletteIdx >= palettes.size()) {
      throw new IllegalArgumentException("Invalid palette index");
    }
    if (cardIdxInHand < 0 || cardIdxInHand >= hand.size()) {
      throw new IllegalArgumentException("Invalid palette index");
    }

    if (!isLosingPalette(palettes.get(paletteIdx))) {
      throw new IllegalStateException("Cannot play to a winning palette.");
    }

    palettes.get(paletteIdx).add(hand.remove(cardIdxInHand));

    if (!isWinningAfterPlay(palettes.get(paletteIdx))) {
      gameIsOver = true;
      gameLost = true;
    } else if (hand.isEmpty()) {
      gameIsOver = true;
    }
  }

  @Override
  public void playToCanvas(int cardIdxInHand) {
    if (!gameHasStarted || gameIsOver) {
      throw new IllegalStateException("Game is not currently playing");
    }
    if (cardIdxInHand < 0 || cardIdxInHand >= handSize) {
      throw new IllegalArgumentException("Card index is invalid");
    }
    if (cardPlayedThisTurn) {
      throw new IllegalStateException("A card has already been played this turn.");
    }
    if (hand.size() == 1) {
      throw new IllegalStateException("Card already played to canvas or there's only one card"
              + "in your hand left.");
    }
    this.canvas = hand.remove(cardIdxInHand);
    cardPlayedThisTurn = true;
  }


  protected boolean isWinningAfterPlay(List<GameCard> palette) {
    int winningPaletteIdx = winningPaletteIndex();
    int currentPaletteIdx = palettes.indexOf(palette);
    return currentPaletteIdx == winningPaletteIdx;
  }

  protected boolean isLosingPalette(List<GameCard> palette) {
    if (!gameHasStarted) {
      throw new IllegalStateException("Game hasn't started.");
    }

    int winningPaletteIdx = winningPaletteIndex();
    int currentPaletteIdx = palettes.indexOf(palette);
    return currentPaletteIdx != winningPaletteIdx;
  }



  @Override
  public void startGame(List<GameCard> deck, boolean shuffle, int numPalettes, int handSize) {
    if (gameHasStarted || gameIsOver) {
      throw new IllegalStateException("Game already started or is over");
    }
    if (numPalettes < 2 || handSize < 1) {
      throw new IllegalArgumentException("Invalid number of palettes or hand size.");
    }
    if (deck == null || deck.size() < (numPalettes + handSize)) {
      throw new IllegalArgumentException("Deck size is too small or contains null cards.");
    }

    Set<GameCard> uniqueCards = new HashSet<>(deck);
    if (deck.contains(null) || (uniqueCards.size() != deck.size())) {
      throw new IllegalArgumentException("Deck contains cards which are null "
              + "or deck isn't unique.");
    }

    this.hand.clear();
    this.deck.clear();
    this.palettes.clear();

    this.deck = new ArrayList<>(deck);
    if (shuffle) {
      if (this.random != null) {
        Collections.shuffle(this.deck, this.random);
      } else {
        Collections.shuffle(this.deck);
      }
    }

    for (int i = 0; i < numPalettes; i++) {
      List<GameCard> palette = new ArrayList<>();
      palette.add(getTopCardOfDeck(this.deck));
      this.palettes.add(palette);
    }

    this.handSize = handSize;
    for (int i = 0; i < handSize; i++) {
      this.hand.add(getTopCardOfDeck(this.deck));
    }

    this.canvas = new GameCard(CardColor.RED);
    this.gameHasStarted = true;
    this.gameIsOver = false;

  }

  @Override
  public int numOfCardsInDeck() {
    if (!gameHasStarted) {
      throw new IllegalStateException("Game hasn't started.");
    }
    return deck.size();
  }

  @Override
  public int numPalettes() {
    if (!gameHasStarted) {
      throw new IllegalStateException("Game hasn't started.");
    }
    return palettes.size();
  }

  @Override
  public int winningPaletteIndex() {
    if (!gameHasStarted) {
      throw new IllegalStateException("Game hasn't started.");
    }

    if (this.getCanvas().getCardColor() == CardColor.RED) {
      return redRule();
    }

    if (this.getCanvas().getCardColor() == CardColor.ORANGE) {
      return orangeRule();
    }

    if (this.getCanvas().getCardColor() == CardColor.BLUE) {
      return blueRule();
    }

    if (this.getCanvas().getCardColor() == CardColor.INDIGO) {
      return indigoRule();
    }

    if (this.getCanvas().getCardColor() == CardColor.VIOLET) {
      return violetRule();
    }

    return -1;
  }

  //------------------ Color Rule -----------------------------------------------------------
  protected int redRule() {
    List<GameCard> highestCardFromEach = new ArrayList<>();
    for (List<GameCard> palette: palettes) {
      highestCardFromEach.add(getHighestCard(palette));
    }
    return highestCardFromEach.indexOf(getHighestCard(highestCardFromEach));
  }


  protected Integer orangeRule() {
    List<Integer> highestFrequencies = new ArrayList<>();

    for (List<GameCard> palette : palettes) {
      Map<Integer, Integer> cardMap = new HashMap<>();
      for (GameCard card : palette) {
        cardMap.put(card.getCardNumber(), cardMap.getOrDefault(card.getCardNumber(), 0) + 1);
      }

      int highestPaletteFrequency = Collections.max(cardMap.values());
      highestFrequencies.add(highestPaletteFrequency);
    }

    return checkTies(highestFrequencies);
  }

  protected Integer blueRule() {
    List<Integer> uniqueColorsFromEach = new ArrayList<>();
    for (List<GameCard> palette : palettes) {
      Set<CardColor> uniqueColors = new HashSet<>();
      for (GameCard card : palette) {
        uniqueColors.add(card.getCardColor());
      }
      uniqueColorsFromEach.add(uniqueColors.size());
    }

    return checkTies(uniqueColorsFromEach);
  }

  protected Integer indigoRule() {
    List<Integer> longestRunLengths = new ArrayList<>();
    for (List<GameCard> palette : palettes) {
      List<Integer> cardNumbers = new ArrayList<>();
      for (GameCard card : palette) {
        cardNumbers.add(card.getCardNumber());
      }

      Collections.sort(cardNumbers);
      longestRunLengths.add(getLongestRun(cardNumbers));
    }

    return checkTies(longestRunLengths);
  }

  protected int violetRule() {
    List<Integer> underFourCountFromEach = new ArrayList<>();

    for (List<GameCard> palette : palettes) {
      int count = 0;
      for (GameCard card : palette) {
        if (card.getCardNumber() < 4) {
          count++;
        }
      }
      underFourCountFromEach.add(count);
    }
    return checkTies(underFourCountFromEach);
  }


  protected GameCard getHighestCard(List<GameCard> thisPalette) {
    GameCard highestCard = thisPalette.get(0);

    for (GameCard card : thisPalette) {
      if (higherCard(card, highestCard)) {
        highestCard = card;
      }
    }
    return highestCard;
  }

  protected boolean higherCard(GameCard card1, GameCard card2) {
    if (card1.getCardNumber() > card2.getCardNumber()) {
      return true;
    } else if (card1.getCardNumber() == card2.getCardNumber()) {
      return card1.getCardColor().getOrder() < card2.getCardColor().getOrder();
    }
    return false;
  }

  // Helper returns the longest run for that palette.
  protected int getLongestRun(List<Integer> sortedCardNumbers) {
    int longestRun = 1;
    int currentRun = 1;

    for (int i = 1; i < sortedCardNumbers.size(); i++) {
      if (sortedCardNumbers.get(i) == sortedCardNumbers.get(i - 1) + 1) {
        currentRun++;
      } else {
        longestRun = Math.max(longestRun, currentRun);
        currentRun = 1;
      }
    }

    return Math.max(longestRun, currentRun);
  }


  //------------------ Checking and breaking ties-----------------------------------------
  protected Integer checkTies(List<Integer> maxFromEachPalette) {
    int maxOverall = Collections.max(maxFromEachPalette);
    List<Integer> tiedPalettes = new ArrayList<>();

    for (int i = 0; i < maxFromEachPalette.size(); i++) {
      if (maxFromEachPalette.get(i) == maxOverall) {
        tiedPalettes.add(i); //adds the index
      }
    }

    if (tiedPalettes.size() == 1) {
      return tiedPalettes.get(0);
    }
    return breakTies(tiedPalettes);
  }

  protected int breakTies(List<Integer> tiedPalettes) {
    List<GameCard> highestCardFromTiedPalettes = new ArrayList<>();
    for (int paletteIndex : tiedPalettes) {
      List<GameCard> palette = palettes.get(paletteIndex);

      List<GameCard> relevantCards = getRelevantCards(palette);
      highestCardFromTiedPalettes.add(getHighestCard(relevantCards));

    }

    GameCard highestCard = getHighestCard(highestCardFromTiedPalettes);
    return tiedPalettes.get(highestCardFromTiedPalettes.indexOf(highestCard));
  }

  //Break ties from relevant sub-palettes depending on the color rule.
  private List<GameCard> getRelevantCards(List<GameCard> palette) {
    List<GameCard> relevantCards = new ArrayList<>();

    switch (this.getCanvas().getCardColor()) {
      case RED:
        relevantCards = Collections.singletonList(getHighestCard(palette));
        break;
      case ORANGE:
        relevantCards = getMostFrequentCards(palette);
        break;
      case BLUE:
        relevantCards = palette; // check for unique = check entire palette
        break;
      case INDIGO:
        relevantCards = getLongestRunCards(palette);
        break;
      case VIOLET:
        relevantCards = getCardsUnderFour(palette);
        break;
      default:
        throw new IllegalStateException("Invalid color rule.");
    }

    return relevantCards;
  }

  // Orange sub-palette
  private List<GameCard> getMostFrequentCards(List<GameCard> palette) {
    Map<Integer, Integer> cardFrequency = new HashMap<>();
    for (GameCard card : palette) {
      cardFrequency.put(card.getCardNumber(),
              cardFrequency.getOrDefault(card.getCardNumber(), 0) + 1);
    }

    int highestFrequency = Collections.max(cardFrequency.values());
    List<GameCard> mostFrequentCards = new ArrayList<>();
    for (GameCard card : palette) {
      if (cardFrequency.get(card.getCardNumber()) == highestFrequency) {
        mostFrequentCards.add(card);
      }
    }
    return mostFrequentCards;
  }

  // Indigo sub-palette
  private List<GameCard> getLongestRunCards(List<GameCard> palette) {
    List<GameCard> sortedPalette = new ArrayList<>(palette);
    sortedPalette.sort(Comparator.comparingInt(GameCard::getCardNumber));
    List<GameCard> longestRun = new ArrayList<>();
    List<GameCard> currentRun = new ArrayList<>();
    currentRun.add(sortedPalette.get(0));

    for (int i = 1; i < sortedPalette.size(); i++) {
      if (sortedPalette.get(i).getCardNumber() == sortedPalette.get(i - 1).getCardNumber() + 1) {
        currentRun.add(sortedPalette.get(i));
      } else {
        if (currentRun.size() > longestRun.size()) {
          longestRun = new ArrayList<>(currentRun);
        }
        currentRun.clear();
        currentRun.add(sortedPalette.get(i));
      }
    }

    if (currentRun.size() > longestRun.size()) {
      longestRun = currentRun;
    }
    return longestRun;
  }

  // Violet sub-palette
  private List<GameCard> getCardsUnderFour(List<GameCard> palette) {
    List<GameCard> cardsUnderFour = new ArrayList<>();
    for (GameCard card : palette) {
      if (card.getCardNumber() < 4) {
        cardsUnderFour.add(card);
      }
    }
    return cardsUnderFour;
  }



  @Override
  public boolean isGameOver() {
    if (!gameHasStarted) {
      throw new IllegalStateException("Game hasn't started.");
    }
    return isGameWon() || gameIsOver;
  }

  protected boolean hasPlayerLost() {
    for (List<GameCard> palette : palettes) {
      if (isLosingPalette(palette)) {
        return true;
      }
    }
    return false;
  }


  @Override
  public boolean isGameWon() {
    if (!gameHasStarted) {
      throw new IllegalStateException("Game hasn't started.");
    }
    if (gameLost) {
      return false;
    } else {
      return hand.isEmpty() && deck.isEmpty();
    }
  }

  @Override
  public List<GameCard> getHand() {
    if (!gameHasStarted) {
      throw new IllegalStateException("Game hasn't started.");
    }
    return new ArrayList<>(hand);
  }

  @Override
  public List<GameCard> getPalette(int paletteNum) {
    if (!gameHasStarted) {
      throw new IllegalStateException("Game hasn't started.");
    }
    if (paletteNum < 0 || paletteNum >= palettes.size()) {
      throw new IllegalArgumentException("Invalid palette number");
    }
    return palettes.get(paletteNum);
  }

  @Override
  public GameCard getCanvas() {
    if (!gameHasStarted) {
      throw new IllegalStateException("Game hasn't started or is over.");
    }
    return this.canvas;
  }

  @Override
  public List<GameCard> getAllCards() {
    List<GameCard> allCards = new ArrayList<>();
    for (int i = 1; i < 8; i++) {
      for (CardColor color: CardColor.values()) {
        allCards.add(new GameCard(color, i));
      }
    }
    return allCards;
  }


}
