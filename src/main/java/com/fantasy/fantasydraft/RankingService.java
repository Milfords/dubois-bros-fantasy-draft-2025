package com.fantasy.fantasydraft;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

@Service
public class RankingService {
	
	private final List<Player> masterRankings;
	private final Map<String, List<Player>> teamKeepers;
	
	public RankingService() {
		
		//Load all players into the draft pool
		this.masterRankings = loadInitialRankings();
		
		//Initialize team keepers map
		this.teamKeepers = new HashMap<>();
		
		//Assign keepers to each team
		setupKeepers(); 
		
		//Remove the keepers from the draft pool
		removeKeepersFromMaster();
	}
	
	private List<Player> loadInitialRankings() {
		
		List<Player> rankings = new ArrayList<>();

		rankings.add(new Player(1, "Ja'Marr Chase", "WR1"));
		rankings.add(new Player(2, "Bijan Robinson", "RB1"));
		rankings.add(new Player(3, "Saquon Barkley", "RB2"));
		rankings.add(new Player(4, "Justin Jefferson", "WR2"));
		rankings.add(new Player(5, "Jahmyr Gibbs", "RB3"));
		rankings.add(new Player(6, "Christian McCaffrey", "RB4"));
		rankings.add(new Player(7, "CeeDee Lamb", "WR3"));
		rankings.add(new Player(8, "Malik Nabers", "WR4"));
		rankings.add(new Player(9, "Nico Collins", "WR5"));
		rankings.add(new Player(10, "Amon-Ra St. Brown", "WR6"));
		rankings.add(new Player(11, "Drake London", "WR7"));
		rankings.add(new Player(12, "Brian Thomas Jr.", "WR8"));
		rankings.add(new Player(13, "Ashton Jeanty", "RB5"));
		rankings.add(new Player(14, "Puca Nacua", "WR9"));
		rankings.add(new Player(15, "Chase Brown", "RB6"));
		rankings.add(new Player(16, "Derrick Henry", "RB7"));
		rankings.add(new Player(17, "De'Von Achane", "RB8"));
		rankings.add(new Player(18, "A.J. Brown", "WR10"));
		rankings.add(new Player(19, "Bucky Irving", "RB9"));
		rankings.add(new Player(20, "Josh Jacobs", "RB10"));
		rankings.add(new Player(21, "Jonathan Taylor", "RB11"));
		rankings.add(new Player(22, "Brock Bowers", "TE1"));
		rankings.add(new Player(23, "Trey BcBride", "TE2"));
		rankings.add(new Player(24, "Ladd McConkey", "WR11"));
		rankings.add(new Player(25, "Kyren Williams", "RB12"));
		rankings.add(new Player(26, "Omarian Hampton", "RB13"));
		rankings.add(new Player(27, "Josh Allen", "QB1"));
		rankings.add(new Player(28, "Lamar Jackson", "QB2"));
		rankings.add(new Player(29, "Jayden Daniels", "QB3"));
		rankings.add(new Player(30, "George Kittle", "TE3"));
		rankings.add(new Player(31, "Kenneth Walker III", "RB14"));
		rankings.add(new Player(32, "Jaxon Smith-Njigba", "WR12"));
		rankings.add(new Player(33, "Tee Higgins", "WR13"));
		rankings.add(new Player(34, "James Cook", "RB15"));
		rankings.add(new Player(35, "Mike Evans", "WR14"));
		rankings.add(new Player(36, "Garrett Wilson", "WR15"));
		rankings.add(new Player(37, "Jalen Hurts", "QB4"));
		rankings.add(new Player(38, "Terry McLaurin", "WR16"));
		rankings.add(new Player(39, "Marvin Harrison Jr.", "WR17"));
		rankings.add(new Player(40, "TreVeyon Henderson", "RB16"));
		rankings.add(new Player(41, "Alvin Kamara", "RB17"));
		rankings.add(new Player(42, "Tetairoa McMillan", "WR18"));
		rankings.add(new Player(43, "Tyreek Hill", "WR19"));
		rankings.add(new Player(44, "Davante Adams", "WR20"));
		rankings.add(new Player(45, "Xavier Worthy", "WR21"));
		rankings.add(new Player(46, "James Conner", "RB18"));
		rankings.add(new Player(47, "DK Metcalf", "WR22"));
		rankings.add(new Player(48, "DeVonta Smith", "WR23"));
		rankings.add(new Player(49, "Travis Hunter", "WR24"));
		rankings.add(new Player(50, "Breece Hall", "RB19"));
		rankings.add(new Player(51, "Chuba Hubbard", "RB20"));
		rankings.add(new Player(52, "RJ Harvey", "RB21"));
		rankings.add(new Player(53, "George Pickens", "WR25"));
		rankings.add(new Player(54, "Emeka Egbuka", "WR26"));
		rankings.add(new Player(55, "Rome Odunze", "WR27"));
		rankings.add(new Player(56, "Rashee Rice", "WR28"));
		rankings.add(new Player(57, "Jaylen Waddle", "WR29"));
		rankings.add(new Player(58, "Tony Pollard", "RB22"));
		rankings.add(new Player(59, "Jameson Williams", "WR30"));
		rankings.add(new Player(60, "Courtland Sutton", "WR31"));
		rankings.add(new Player(61, "Calvin Ridley", "WR32"));
		rankings.add(new Player(62, "DJ Moore", "WR33"));
		rankings.add(new Player(63, "Isiah Pacheco", "RB23"));
		rankings.add(new Player(64, "Zay Flowers", "WR34"));
		rankings.add(new Player(65, "Chris Olave", "WR35"));
		rankings.add(new Player(66, "Ricky Pearsall", "WR36"));
		rankings.add(new Player(67, "Matthew Golden", "WR37"));
		rankings.add(new Player(68, "Tyrone Tracy Jr.", "RB24"));
		rankings.add(new Player(69, "D'Andre Swift", "RB25"));
		rankings.add(new Player(70, "Sam LaPorta", "TE4"));
		rankings.add(new Player(71, "David Montgomery", "RB26"));
		rankings.add(new Player(72, "Kaleb Johnson", "RB27"));
		rankings.add(new Player(73, "Aaron Jones Sr.", " RB28"));
		rankings.add(new Player(74, "Jordan Mason", "RB29"));
		rankings.add(new Player(75, "Jordan Addison", "WR38"));
		rankings.add(new Player(76, "Jerry Jeudy", "WR39"));
		rankings.add(new Player(77, "Jaylen Warren", "RB30"));
		rankings.add(new Player(78, "Joe Burrow", "QB5"));
		rankings.add(new Player(79, "Jauan Jennings", "WR40"));
		rankings.add(new Player(80, "Jacory Croskey-Merritt", "RB31"));
		rankings.add(new Player(81, "Stefon Diggs", "WR41"));
		rankings.add(new Player(82, "Jakobi Meyers", "WR42"));
		rankings.add(new Player(83, "Keon Coleman", "WR43"));
		rankings.add(new Player(84, "T.J. Hockenson", "TE5"));
		rankings.add(new Player(85, "Deebo Samuel Sr.", "WR44"));
		rankings.add(new Player(86, "Tucker Kraft", "TE6"));
		rankings.add(new Player(87, "Mark Andrews", "TE7"));
		rankings.add(new Player(88, "Jayden Reed", "WR45"));
		rankings.add(new Player(89, "Khalil Shakir", "WR46"));
		rankings.add(new Player(90, "J.K. Dobbins", "RB32"));
		rankings.add(new Player(91, "Braelon Allen", "RB33"));
		rankings.add(new Player(92, "Zach Charbonnet", "RB34"));
		rankings.add(new Player(93, "Josh Downs", "WR47"));
		rankings.add(new Player(94, "Travis Kelce", "TE8"));
		rankings.add(new Player(95, "Tank Bigsby", "RB35"));
		rankings.add(new Player(96, "Bhayshul Tuten", "RB36"));
		rankings.add(new Player(97, "Travis Etienne Jr.", "RB37"));
		rankings.add(new Player(98, "Trey Benson", "RB38"));
		rankings.add(new Player(99, "Austin Ekeler", "RB39"));
		rankings.add(new Player(100, "Patrick Mahomes", "QB6"));
		rankings.add(new Player(101, "Bo Nix", "QB7"));
		rankings.add(new Player(102, "David Njoku", "TE9"));
		rankings.add(new Player(103, "Cooper Kupp", "WR48"));
		rankings.add(new Player(104, "Rashid Shaheed", "WR49"));
		rankings.add(new Player(105, "Evan Engram", "TE10"));
		rankings.add(new Player(106, "Tyler Warren", "TE11"));
		rankings.add(new Player(107, "Brock Purdy", "QB8"));
		rankings.add(new Player(108, "Baker Mayfield", "QB9"));
		rankings.add(new Player(109, "Caleb Williams", "QB10"));
		rankings.add(new Player(110, "Javonte Williams", "RB40"));
		rankings.add(new Player(111, "Dak Prescott", "QB11"));
		rankings.add(new Player(112, "Kyler Murray", "QB12"));
		rankings.add(new Player(113, "Chris Godwin Jr.", "WR50"));
		rankings.add(new Player(114, "Drake Maye", "QB13"));
		rankings.add(new Player(115, "Michael Pittman Jr.", "WR51"));
		rankings.add(new Player(116, "Chistian Kirk", "WR52"));
		rankings.add(new Player(117, "Dalton Kincaid", "TE12"));
		rankings.add(new Player(118, "Colston Loveland", "TE13"));
		rankings.add(new Player(119, "Rhamondre Stevenson", "RB41"));
		rankings.add(new Player(120, "Jayden Higgins", "WR53"));
		rankings.add(new Player(121, "Luther Burden III", "WR54"));
		rankings.add(new Player(122, "Just Herbert", "QB14"));
		rankings.add(new Player(123, "Cam Skattebo", "RB42"));
		rankings.add(new Player(124, "Jaydon Blue", "RB43"));
		rankings.add(new Player(125, "Ray Davis", "RB44"));
		rankings.add(new Player(126, "Nick Chubb", "RB45"));
		rankings.add(new Player(127, "Brian Robinson Jr.", "RB46"));
		rankings.add(new Player(128, "Dylan Sampson", "RB47"));
		rankings.add(new Player(129, "Tyjae Spears", "RB48"));
		rankings.add(new Player(130, "J.J. McCarthy", "QB15"));
		rankings.add(new Player(131, "Darnell Mooney", "WR55"));
		rankings.add(new Player(132, "Brandon Aiyuk", "WR56"));
		rankings.add(new Player(133, "Rachaad White", "RB49"));
		rankings.add(new Player(134, "Quinshon Judkins", "RB50"));
		rankings.add(new Player(135, "Will Shipley", "RB51"));
		rankings.add(new Player(136, "Justin Fields", "QB16"));
		rankings.add(new Player(137, "Keenan Allen", "WR57"));
		rankings.add(new Player(138, "Tyler Allgeier", "RB52"));
		rankings.add(new Player(139, "Rico Dowdle", "RB53"));
		rankings.add(new Player(140, "Ollie Gordon II", "RB54"));
		rankings.add(new Player(141, "Woody Marks", "RB55"));
		rankings.add(new Player(142, "Dallas Goedert", "TE14"));
		rankings.add(new Player(143, "Jake Ferguson", "TE15"));
		rankings.add(new Player(144, "Rashod Bateman", "WR58"));
		rankings.add(new Player(145, "Marvin Mims Jr.", "WR59"));
		rankings.add(new Player(146, "Kyle Monangai", "RB56"));
		rankings.add(new Player(147, "Joe Mixon", "RB57"));
		rankings.add(new Player(148, "Chris Rodriguez Jr.", "RB58"));
		rankings.add(new Player(149, "Kyle Pitts Sr.", "TE16"));
		rankings.add(new Player(150, "Chig Okonkwo", "TE17"));
		rankings.add(new Player(151, "Cedric Tillman", "WR60"));
		rankings.add(new Player(152, "Kyle Williams", "WR61"));
		rankings.add(new Player(153, "Jordan Love", "QB17"));
		rankings.add(new Player(154, "DeMario Douglas", "WR62"));
		rankings.add(new Player(155, "Jared Goff", "QB18"));
		rankings.add(new Player(156, "C.J. Stroud", "QB19"));
		rankings.add(new Player(157, "Joshua Palmer", "WR63"));
		rankings.add(new Player(158, "Tre' Harris", "WR64"));
		rankings.add(new Player(159, "Wan'Dale Robinson", "WR65"));
		rankings.add(new Player(160, "Zach Ertz", "TE18"));
		rankings.add(new Player(161, "Trevor Lawrence", "QB20"));
		rankings.add(new Player(162, "Bryce Young", "QB21"));
		rankings.add(new Player(163, "Hunter Henry", "TE19"));
		rankings.add(new Player(164, "Jarquez Hunter", "RB59"));
		rankings.add(new Player(165, "Marquise Brown", "WR66"));
		rankings.add(new Player(166, "Xavier Legette", "WR67"));
		rankings.add(new Player(167, "DJ Giddens", "RB60"));
		rankings.add(new Player(168, "Tahj Brooks", "RB61"));
		rankings.add(new Player(169, "Jerome Ford", "RB62"));
		rankings.add(new Player(170, "Keaton Mitchell", "RB63"));
		rankings.add(new Player(171, "Sean Tucker", "RB64"));
		rankings.add(new Player(172, "Geno Smith", "QB22"));
		rankings.add(new Player(173, "Michael Penix Jr.", "QB23"));
		rankings.add(new Player(174, "Romeo Doubs", "WR68"));
		rankings.add(new Player(175, "Adam Thielen", "WR69"));
		rankings.add(new Player(176, "Pat Bryant", "WR70"));
		rankings.add(new Player(177, "Elic Ayomanor", "WR71"));
		rankings.add(new Player(178, "Blake Corum", "RB65"));
		rankings.add(new Player(179, "Jonnu Smith", "TE20"));
		rankings.add(new Player(180, "Jalen Royals", "WR72"));
		rankings.add(new Player(181, "Isaac TeSlaa", "WR73"));
		rankings.add(new Player(182, "Cam Ward", "QB24"));
		rankings.add(new Player(183, "Brenton Strange", "TE21"));
		rankings.add(new Player(184, "Mason Taylor", "TE22"));
		rankings.add(new Player(185, "Tory Horton", "WR74"));
		rankings.add(new Player(186, "Tua Tagovailoa", "QB25"));
		rankings.add(new Player(187, "Dont'e Thorton Jr.", "WR75"));
		rankings.add(new Player(188, "Darren Waller", "TE23"));
		rankings.add(new Player(189, "Kendre Miller", "RB66"));
		rankings.add(new Player(190, "Dameon Pierce", "RB67"));
		rankings.add(new Player(191, "Jaylen Wright", "RB68"));
		rankings.add(new Player(192, "Brashard Smith", "RB69"));
		rankings.add(new Player(193, "Matthew Stafford", "QB26"));
		rankings.add(new Player(194, "Najee Harris", "RB70"));
		rankings.add(new Player(195, "Elijah Arroyo", "TE24"));
		rankings.add(new Player(196, "Isaiah Likely", "TE25"));
		rankings.add(new Player(197, "Mike Gesicki", "TE26"));
		rankings.add(new Player(198, "Ja'Tavion Sanders", "TE27"));
		rankings.add(new Player(199, "Isaac Guerendo", "RB71"));
		rankings.add(new Player(200, "Troy Franklin", "WR76"));
//		rankings.add(new Player(201, , ));
//		rankings.add(new Player(202, , ));
//		rankings.add(new Player(203, , ));
//		rankings.add(new Player(204, , ));
//		rankings.add(new Player(205, , ));
//		rankings.add(new Player(206, , ));
//		rankings.add(new Player(207, , ));
//		rankings.add(new Player(208, , ));
//		rankings.add(new Player(209, , ));
//		rankings.add(new Player(210, , ));
//		rankings.add(new Player(211, , ));
//		rankings.add(new Player(212, , ));
//		rankings.add(new Player(213, , ));
//		rankings.add(new Player(214, , ));
//		rankings.add(new Player(215, , ));
//		rankings.add(new Player(216, , ));
//		rankings.add(new Player(217, , ));
//		rankings.add(new Player(218, , ));
//		rankings.add(new Player(219, , ));
//		rankings.add(new Player(220, , ));
//		rankings.add(new Player(221, , ));
//		rankings.add(new Player(222, , ));
//		rankings.add(new Player(223, , ));
//		rankings.add(new Player(224, , ));
//		rankings.add(new Player(225, , ));
//		rankings.add(new Player(226, , ));
//		rankings.add(new Player(227, , ));
//		rankings.add(new Player(228, , ));
//		rankings.add(new Player(229, , ));
//		rankings.add(new Player(230, , ));
//		rankings.add(new Player(231, , ));
//		rankings.add(new Player(232, , ));
//		rankings.add(new Player(233, , ));
//		rankings.add(new Player(234, , ));
//		rankings.add(new Player(235, , ));
//		rankings.add(new Player(236, , ));
//		rankings.add(new Player(237, , ));
//		rankings.add(new Player(238, , ));
//		rankings.add(new Player(239, , ));
//		rankings.add(new Player(240, , ));
//		rankings.add(new Player(241, , ));
//		rankings.add(new Player(242, , ));
//		rankings.add(new Player(243, , ));
//		rankings.add(new Player(244, , ));
//		rankings.add(new Player(245, , ));
//		rankings.add(new Player(246, , ));
//		rankings.add(new Player(247, , ));
//		rankings.add(new Player(248, , ));
//		rankings.add(new Player(249, , ));
//		rankings.add(new Player(250, , ));
//		rankings.add(new Player(251, , ));
//		rankings.add(new Player(252, , ));
//		rankings.add(new Player(253, , ));
//		rankings.add(new Player(254, , ));
//		rankings.add(new Player(255, , ));
//		rankings.add(new Player(256, , ));
//		rankings.add(new Player(257, , ));
//		rankings.add(new Player(258, , ));
//		rankings.add(new Player(259, , ));
//		rankings.add(new Player(260, , ));
//		rankings.add(new Player(261, , ));
//		rankings.add(new Player(262, , ));
//		rankings.add(new Player(263, , ));
//		rankings.add(new Player(264, , ));
//		rankings.add(new Player(265, , ));
//		rankings.add(new Player(266, , ));
//		rankings.add(new Player(267, , ));
//		rankings.add(new Player(268, , ));
//		rankings.add(new Player(269, , ));
//		rankings.add(new Player(270, , ));
//		rankings.add(new Player(271, , ));
//		rankings.add(new Player(272, , ));
//		rankings.add(new Player(273, , ));
//		rankings.add(new Player(274, , ));
//		rankings.add(new Player(275, , ));
//		rankings.add(new Player(276, , ));
//		rankings.add(new Player(277, , ));
//		rankings.add(new Player(278, , ));
//		rankings.add(new Player(279, , ));
//		rankings.add(new Player(280, , ));
//		rankings.add(new Player(281, , ));
//		rankings.add(new Player(282, , ));
//		rankings.add(new Player(283, , ));
//		rankings.add(new Player(284, , ));
//		rankings.add(new Player(285, , ));
//		rankings.add(new Player(286, , ));
//		rankings.add(new Player(287, , ));
//		rankings.add(new Player(288, , ));
//		rankings.add(new Player(289, , ));
//		rankings.add(new Player(290, , ));
//		rankings.add(new Player(291, , ));
//		rankings.add(new Player(292, , ));
//		rankings.add(new Player(293, , ));
//		rankings.add(new Player(294, , ));
//		rankings.add(new Player(295, , ));
//		rankings.add(new Player(296, , ));
//		rankings.add(new Player(297, , ));
//		rankings.add(new Player(298, , ));
//		rankings.add(new Player(299, , ));
//		rankings.add(new Player(300, , ));
		
		return rankings;
		
	}

	private void setupKeepers() {
		
		//Pick existing Player objects from masterRankings
		addKeeperToTeam("Morgan Likes Men", "Drake London");
		addKeeperToTeam("Morgan Likes Men", "Malik Nabers");
		addKeeperToTeam("White Moody Love", "Jahmyr Gibbs");
		addKeeperToTeam("White Moody Love", "Kenneth Walker III");
		addKeeperToTeam("Randy Lahey", "Xavier Worthy");
		addKeeperToTeam("Randy Lahey", "Jared Goff");
		addKeeperToTeam("Buckybeasts", "Bijan Robinson");
		addKeeperToTeam("Buckybeasts", "Bo Nix");
		addKeeperToTeam("Catalina Wine Mixon", "Justin Jefferson");
		addKeeperToTeam("Catalina Wine Mixon", "Josh Allen");
		addKeeperToTeam("Obi-Wan Jakobi", "Tee Higgins");
		addKeeperToTeam("Obi-Wan Jakobi", "Chase Brown");
		addKeeperToTeam("Fantasy Madden Curse", "Chuba Hubbard");
		addKeeperToTeam("Fantasy Madden Curse", "DJ Moore");
		addKeeperToTeam("Fantasy White Sox", "Josh Jacobs");
		addKeeperToTeam("Fantasy White Sox", "Brian Thomas Jr.");
		addKeeperToTeam("Saquon Deez Nuts", "Jalen Hurts");
		addKeeperToTeam("Saquon Deez Nuts", "Ladd McConkey");
		addKeeperToTeam("MaltedMilfBalls", "CeeDee Lamb");
		addKeeperToTeam("MaltedMilfBalls", "Brock Bowers");
		addKeeperToTeam("ThisTeamWillWin", "Kyren Williams");
		addKeeperToTeam("ThisTeamWillWin", "Lamar Jackson");
		addKeeperToTeam("Money Line Mateer", "Bucky Irving");
		addKeeperToTeam("Money Line Mateer", "Ja'Marr Chase");
		
	}
	
	private void addKeeperToTeam(String teamName, String playerName) {
		
		//Find the existing player object
		Player keeper = masterRankings.stream()
				.filter(p -> p.getPlayerName().equals(playerName))
				.findFirst()
				.orElseThrow();
		
		//Add the team roster (map)
		teamKeepers.computeIfAbsent(teamName, k -> new ArrayList<>())
			.add(keeper);
		
	}
	
	private void removeKeepersFromMaster() {
		
		//Flatten all keepers into a set
		Set<Player> keepers = teamKeepers.values().stream()
				.flatMap(List::stream)
				.collect(Collectors.toSet());
		
		//Remove keepers from draft pool rankings
		masterRankings.removeAll(keepers);
		
	}
	
	public List<Player> getDraftPool() {
		return masterRankings;
	}
	
	public Map<String, List<Player>> getTeamKeepers() {
		return teamKeepers;
	}
	
	public List<Player> getRoster(String teamName) {
		return teamKeepers.getOrDefault(teamName, Collections.emptyList());
	}
	
}
