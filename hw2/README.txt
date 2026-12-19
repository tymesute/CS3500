Changes for HW3:
- Improved clarity of Javadoc according to feedback
- Made the mistake in HW2 of changing the type that RedGameModel takes in, fixed that for HW3

Changes for HW4:
Model
- Created an AbstractSoloRed class and have AbstractSoloRedModel and AdvancedSoloRedGameModel extend it, overriding necessary methods.
- The old method implementation of breakTies got the highest card from the ENTIRE palette to compare tied palettes using the Red rule. This failed the hidden tests between breakTies should get the highest card from the sub-palette used to win that color rule. Fixed that.


Tests
- Created AbstractSoloRedTest and AbstractSoloRedControllerTest to test both models and their implementation with the controller
- Used the factory method pattern to return instances of each model to work with the abstract classes.
- Tested Red Game Creator
