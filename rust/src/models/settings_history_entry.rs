// this file is @generated
use super::settings_change::SettingsChange;

/// A line of the settings history: who, when, from → to.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct SettingsHistoryEntry {
    pub at: chrono::DateTime<chrono::Utc>,

    /// Absent on a recovered line that did not name the person.
    pub by: Option<uuid::Uuid>,

    pub changes: Vec<SettingsChange>,

    pub id: uuid::Uuid,

    pub recovered: bool,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SettingsHistoryEntry {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        at: chrono::DateTime<chrono::Utc>,
        changes: Vec<SettingsChange>,
        id: uuid::Uuid,
        recovered: bool,
    ) -> Self {
        Self {
            at,
            by: None,
            changes,
            id,
            recovered,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for SettingsHistoryEntry {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("at")?;
        let field_1 = fields.optional("by")?;
        let field_2 = fields.required("changes")?;
        let field_3 = fields.required("id")?;
        let field_4 = fields.required("recovered")?;
        let rest = fields.rest()?;
        Ok(Self {
            at: field_0,
            by: field_1,
            changes: field_2,
            id: field_3,
            recovered: field_4,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SettingsHistoryEntry {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("at", &self.at)?;
        crate::models::codec::put_some(out, "by", &self.by)?;
        out.put("changes", &self.changes)?;
        out.put("id", &self.id)?;
        out.put("recovered", &self.recovered)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SettingsHistoryEntry {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SettingsHistoryEntry {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
