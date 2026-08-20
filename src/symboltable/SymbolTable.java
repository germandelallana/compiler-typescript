package symboltable;

import java.util.*;
import ast.definitions.Definition;

public class SymbolTable {

		private int scope = 0;
		private List<Map<String, Definition>> table;

		public SymbolTable() {
			table = new ArrayList<>();
			table.add(new HashMap<String, Definition>());
		}

		public void set() {
			table.add(new HashMap<String, Definition>());
			scope++;
		}

		public void reset() {
			table.remove(table.get(scope));
			scope--;
		}

		public boolean insert(Definition definition) {
			if (findInCurrentScope(definition.getName())) {
				return false;
			} else {
				table.get(scope).put(definition.getName(), definition);
				definition.setScope(scope);
				return true;
			}
		}

		public Definition find(String id) {
			for (int i = scope; i >= 0; i--) {
				if (table.get(i).containsKey(id)) {
					return table.get(i).get(id);
				}
			}
			return null;
		}

		//package-protected for testing pourposes
		boolean findInCurrentScope(String id) {
			return table.get(scope).containsKey(id);
		}
	}
