package com.csc.fsg.life.rest.options;

/* Modifications: ENH1332, ENH1323 */

public class OptionsConstants 
{
	public enum OptionsParams {
		PRODUCER_INQUIRY("Producers Inquiry", "Get Producers", "fetchProducers", true),
		CONTACT_INQUIRY("Contact Inquiry", "Get Contacts","fetchContacts", true ),
		CONTACT_ADD("Contact ADD", "Post Contacts","addContacts", true ),
		NOTE_INQUIRY("Note Inquiry", "Get Notes","fetchNotes", true ),
		NOTE_ADD("Note ADD", "Post Notes","addNote", true ),
		ADDRESS_INQUIRY("Address Inquiry", "Get Addresses","fetchAddresses", true ),
		ADDRESS_ADD("Address ADD", "Post Address","addAddress", true ),
		APPOINTMENT_LOA_INQUIRY("Appointment Inquiry", "Get Appointment","fetchAppointments", true );
		
		private final String optionsTitle;
		private final String linksTitle;
		private final String linksRel;
		private final boolean resourceType; 
		
		OptionsParams(final String optionsTitle, final String linksTitle, final String linksRel, boolean resourceType) {
			this.optionsTitle = optionsTitle;
			this.linksTitle = linksTitle;
			this.linksRel = linksRel;
			this.resourceType = resourceType;
		}
		
		public String getOptionsTitle() {
			return optionsTitle;
		}
		public String getLinksTitle() {
			return linksTitle;
		}
		public String getLinksRel() {
			return linksRel;
		}
		public boolean isCollection() {
			return resourceType;
		}
	}
}
