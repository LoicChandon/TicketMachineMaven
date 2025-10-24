package ticketmachine;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class TicketMachineTest {
	private static final int PRICE = 50; // Une constante

	private TicketMachine machine; // l'objet à tester

	@BeforeEach
	public void setUp() {
		machine = new TicketMachine(PRICE); // On initialise l'objet à tester
	}

	@Test
	// On vérifie que le prix affiché correspond au paramètre passé lors de
	// l'initialisation
	// S1 : le prix affiché correspond à l’initialisation.
	void priceIsCorrectlyInitialized() {
		// Paramètres : valeur attendue, valeur effective, message si erreur
		assertEquals(PRICE, machine.getPrice(), "Initialisation incorrecte du prix");
	}

	@Test
	// S2 : la balance change quand on insère de l’argent
	void insertMoneyChangesBalance() {
		// GIVEN : une machine vierge (initialisée dans @BeforeEach)
		// WHEN On insère de l'argent
		machine.insertMoney(10);
		machine.insertMoney(20);
		// THEN La balance est mise à jour, les montants sont correctement additionnés
		assertEquals(10 + 20, machine.getBalance(), "La balance n'est pas correctement mise à jour");
	}

	@Test
	// S3 : on n’imprime pas leticket si le montant inséré est insuffisant 
	void ticketNotPrintedIfInsufficientBalance() {
		// GIVEN : une machine vierge (initialisée dans @BeforeEach)
		// WHEN On insère un montant insuffisant
		//machine.insertMoney(0);
		// THEN La tentative d'impression échoue
		assertFalse(machine.printTicket(), "Le ticket a été imprimé malgré un solde insuffisant");
	}

	@Test
	// S4 :  on imprime le ticket si le montant inséré est suffisant
	void ticketPrintedIfSufficientBalance() {
		// GIVEN : une machine vierge (initialisée dans @BeforeEach)
		// WHEN On insère un montant suffisant
		machine.insertMoney(PRICE);
		// THEN La tentative d'impression réussit
		assertEquals(true, machine.printTicket(), "Le ticket n'a pas été imprimé malgré un solde suffisant");
	}

	@Test
	// S5 : Quand on imprime un ticket la balance est décrémentée du prix du ticket
	void balanceDecrementedWhenTicketPrinted() {
		// GIVEN : une machine vierge (initialisée dans @BeforeEach)
		// WHEN On insère un montant suffisant et on imprime un ticket
		machine.insertMoney(PRICE + 20);
		machine.printTicket();
		// THEN La balance est décrémentée du prix du ticket
		assertEquals(20, machine.getBalance(), "La balance n'a pas été décrémentée du prix du ticket");
	}

	@Test
	// S6 : le montant collecté est mis à jour quand on imprime un ticket (pas avant)
	void totalUpdatedWhenTicketPrinted() {
		// GIVEN : une machine vierge (initialisée dans @BeforeEach)
		// WHEN On insère un montant suffisant et on imprime un ticket
		machine.insertMoney(PRICE);
		machine.printTicket();
		// THEN Le montant collecté est mis à jour
		assertEquals(PRICE, machine.getTotal(), "Le montant collecté n'a pas été mis à jour après impression du ticket");
	}

	@Test
	// S7 : refund() rend correctement la monnaie
	void refundReturnsBalance() {
		// GIVEN : une machine vierge (initialisée dans @BeforeEach)
		// WHEN On insère un montant
		machine.insertMoney(30);
		// THEN refund() rend ce montant
		assertEquals(30, machine.refund(), "refund() n'a pas rendu le bon montant");
	}

	@Test
	// S8 : refund()remet la balance à zéro
	void refundResetsBalance() {
		// GIVEN : une machine vierge (initialisée dans @BeforeEach)
		// WHEN On insère un montant et on demande un remboursement
		machine.insertMoney(30);
		machine.refund();
		// THEN La balance est remise à zéro
		assertEquals(0, machine.getBalance(), "refund() n'a pas remis la balance à zéro");
	}

	@Test
	// S9 : on ne peut pas insérer un montant négatif
	void insertNegativeAmountThrowsException() {
		// GIVEN : une machine vierge (initialisée dans @BeforeEach)
		// WHEN & THEN On essaie d'insérer un montant négatif et une exception est levée
		try {
			machine.insertMoney(-10);
		} catch (IllegalArgumentException e) {
			// Test réussi
			return;
		}
		// Si on arrive ici, c'est que l'exception n'a pas été levée : échec du test
		throw new AssertionError("L'insertion d'un montant négatif n'a pas levé d'exception");
	}

	@Test
	// S10 : on ne peut pas créer de machine qui délivre des tickets dont le prix est négatif
	void createMachineWithNegativePriceThrowsException() {
		// WHEN & THEN On essaie de créer une machine avec un prix négatif et une exception est levée
		try {
			TicketMachine badMachine = new TicketMachine(-50);
		} catch (IllegalArgumentException e) {
			// Test réussi
			return;
		}
		// Si on arrive ici, c'est que l'exception n'a pas été levée : échec du test
		throw new AssertionError("La création d'une machine avec un prix négatif n'a pas levé d'exception");
	}

}
