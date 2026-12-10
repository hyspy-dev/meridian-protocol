// Auto-generated - do not edit
package meridian.protocol;

import meridian.protocol.io.ProtocolException;

public enum InputKey {
    A(0),
    B(1),
    C(2),
    D(3),
    E(4),
    F(5),
    G(6),
    H(7),
    I(8),
    J(9),
    K(10),
    L(11),
    M(12),
    N(13),
    O(14),
    P(15),
    Q(16),
    R(17),
    S(18),
    T(19),
    U(20),
    V(21),
    W(22),
    X(23),
    Y(24),
    Z(25),
    Number1(26),
    Number2(27),
    Number3(28),
    Number4(29),
    Number5(30),
    Number6(31),
    Number7(32),
    Number8(33),
    Number9(34),
    Number0(35),
    Return(36),
    Backspace(37),
    Tab(38),
    Space(39),
    Minus(40),
    Equals(41),
    LeftBracket(42),
    RightBracket(43),
    Backslash(44),
    Semicolon(45),
    Apostrophe(46),
    Comma(47),
    Period(48),
    CapsLock(49),
    F1(50),
    F2(51),
    F3(52),
    F4(53),
    F5(54),
    F6(55),
    F7(56),
    F8(57),
    F9(58),
    F10(59),
    F11(60),
    F12(61),
    Insert(62),
    Home(63),
    PageUp(64),
    Delete(65),
    End(66),
    PageDown(67),
    Right(68),
    Left(69),
    Down(70),
    Up(71),
    NumLockClear(72),
    KpDivide(73),
    KpMultiply(74),
    KpMinus(75),
    KpPlus(76),
    KpEnter(77),
    Kp1(78),
    Kp2(79),
    Kp3(80),
    Kp4(81),
    Kp5(82),
    Kp6(83),
    Kp7(84),
    Kp8(85),
    Kp9(86),
    Kp0(87),
    KpPeriod(88),
    LCtrl(89),
    LShift(90),
    LAlt(91),
    LGui(92),
    RCtrl(93),
    RShift(94),
    RAlt(95),
    RGui(96);

    public static final InputKey[] VALUES = values();

    private final int value;

    InputKey(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }

    public static InputKey fromValue(int value) {
        if (value >= 0 && value < VALUES.length) {
            return VALUES[value];
        }
        throw ProtocolException.invalidEnumValue("InputKey", value);
    }
}