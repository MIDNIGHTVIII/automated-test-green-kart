Feature: GREENKART Test
    Feature for GREENKART Test

#GREENKART HOME PAGE
#TC-001
    Scenario: customer click add item to cart
        Given customer entered greenkart homepage
        When customer click add item to cart
        Then the item should be add to cart
#TC-002
    Scenario: customer click incress item and add item to cart
        Given customer entered greenkart homepage
        When customer click incress item add item to cart
        Then the item should be add to cart more than one quantity
#TC-003
    Scenario: customer check item and total amount
        Given customer entered greenkart homepage
        And customer added item to cart
        When customer click bag icon
        Then bag icon should show item and total amount correctly
#TC-004
    Scenario: customer remove needless item
        Given customer entered greenkart homepage
        And customer added item to cart
        And customer clicked bag icon
        When customer click remove needless item
        Then the item should be remove
#TC-005
    Scenario: customer click proceed to checkout
        Given customer entered greenkart homepage
        And customer added item to cart
        And customer clicked bag icon
        When customer click proceed to checkout
        Then customer should navigate to cart page

#SEARCH FUNCTION
#TC-006
    Scenario: customer search "potato"
        Given customer entered greenkart homepage
        When customer search "Potato"
        Then display should show only potato product
#TC-007
    Scenario Outline: customer search invalid word
        Given customer entered greenkart homepage
        When customer search "<word>" invalid word
        Then display should show no product
        Examples:
        | word |
        | ญนะฟะน |
        | Pototo |

# #CART PAGE
#TC-008
    Scenario: customer check name of item
        Given customer entered greenkart homepage
        And customer added three item to cart
        And customer clicked bag icon
        And customer clicked proceed to checkout
        Then the name of item should match the item that selected
#TC-009
    Scenario: customer check total quantity and total amount
        Given customer entered greenkart homepage
        And customer added three item to cart
        And customer clicked bag icon
        And customer clicked proceed to checkout
        Then total quantity and total amount should correct
#TC-010
    Scenario: customer click place order
        Given customer entered greenkart homepage
        And customer added three item to cart
        And customer clicked bag icon
        And customer clicked proceed to checkout
        When customer click place order
        Then customer should navigate to shipping info page
#TC-011
    Scenario: customer fill blank promo code
        Given customer entered greenkart homepage
        And customer added three item to cart
        And customer clicked bag icon
        And customer clicked proceed to checkout
        When customer fill blank promo code and click apply
        Then display should show invalid code
#TC-012
    Scenario: customer fill invalid promo code
        Given customer entered greenkart homepage
        And customer added three item to cart
        And customer clicked bag icon
        And customer clicked proceed to checkout
        When customer fill "<promoCode>" invalid promo code and click apply
        Then display should show invalid code
        Examples:
            | promoCode |
            | code |
            | -100000000000000 |
            | 1234 |
            | promo |
            | 100% |

#CHECKOUT PAGE
#TC-013
    Scenario: customer select country
        Given customer entered greenkart homepage
        And customer added three item to cart
        And customer clicked bag icon
        And customer clicked proceed to checkout
        And customer clicked place order
        When customer select Country
        Then select box should show united states
#TC-014
    Scenario: customer choose country check term&conditions and click proceed button
        Given customer entered greenkart homepage
        And customer added three item to cart
        And customer clicked bag icon
        And customer clicked proceed to checkout
        And customer clicked place order
        When customer choose country check term&conditions and click proceed button
        Then display should show successful message
#TC-015
    Scenario: customer choose country and click proceed button
        Given customer entered greenkart homepage
        And customer added three item to cart
        And customer clicked bag icon
        And customer clicked proceed to checkout
        And customer clicked place order
        When customer choose country and click proceed button
        Then display should show please accept Terms&Conditions
#TC-016
    Scenario: customer dose not choose country check term&conditions and click proceed button
        Given customer entered greenkart homepage
        And customer added three item to cart
        And customer clicked bag icon
        And customer clicked proceed to checkout
        And customer clicked place order
        When customer dose not choose country check term&conditions and click proceed button
        Then display should show please choose country
