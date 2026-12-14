/*
 * SPDX-License-Identifier: AGPL-3.0-or-later
 * 
 * Copyright (C) 2023 Ministero della Salute
 * 
 * This program is free software: you can redistribute it and/or modify it under the terms of the GNU Affero General Public License as published by the Free Software Foundation, either version 3 of the License, or (at your option) any later version.
 * 
 * This program is distributed in the hope that it will be useful, but WITHOUT ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the GNU Affero General Public License for more details.
 * 
 * You should have received a copy of the GNU Affero General Public License along with this program. If not, see <https://www.gnu.org/licenses/>.
 */
package it.finanze.sanita.fse2.ms.gtw.garbage.config;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class Constants {
	
	public static final String SEND_TO_INI = "SEND_TO_INI";
	public static final String UAR_FINAL_STATUS = "UAR_FINAL_STATUS";
	public static final String VALIDATION = "VALIDATION";
	public static final String VALIDATION_VERIFICA_MESSAGE = "Attenzione - è stato chiamato l'endpoint di validazione con VERIFICA";

	@NoArgsConstructor(access = AccessLevel.PRIVATE)
	public static final class Collections {

			public static final String TRANSACTION_DATA = "transaction_data";

			public static final String INI_EDS_INVOCATION = "ini_eds_invocation";

			public static final String VALIDATED_DOCUMENTS = "validated_documents";

			public static final String SCHEMA = "schema";

			public static final String SCHEMATRON = "schematron";
			
			public static final String FHIR_TRANSFORM = "transform";
			
			public static final String TERMINOLOGY = "terminology";
			
			public static final String DICTIONARY = "dictionary";

	}

	@NoArgsConstructor(access = AccessLevel.PRIVATE)
	public static final class ConfigItems {

		public static final String SUCCESS_TRANSACTION_RETENTION_HOURS = "SUCCESS";

	}

	@NoArgsConstructor(access = AccessLevel.PRIVATE)
	public static final class Profile {

		public static final String TEST = "test";

		public static final String TEST_PREFIX = "test_";

		public static final String DEV = "dev";


	}
	
	@NoArgsConstructor(access = AccessLevel.PRIVATE)
	public static final class Properties {
		public static final String MS_NAME = "gtw-config";
	}
}
