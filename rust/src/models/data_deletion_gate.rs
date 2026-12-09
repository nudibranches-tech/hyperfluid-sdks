// this file is @generated

/// Who may delete the data of a decommissioned place, and what still stands in the way.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct DataDeletionGate {
    /// `data_deleted`, `backup_not_completed: <cluster>`.
    pub blockers: Vec<String>,

    /// The team that deletes: the owner team, alone.
    pub deleter_team: Option<uuid::Uuid>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DataDeletionGate {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(blockers: Vec<String>) -> Self {
        Self {
            blockers,
            deleter_team: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for DataDeletionGate {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("blockers")?;
        let field_1 = fields.optional("deleter_team")?;
        let rest = fields.rest()?;
        Ok(Self {
            blockers: field_0,
            deleter_team: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DataDeletionGate {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("blockers", &self.blockers)?;
        crate::models::codec::put_some(out, "deleter_team", &self.deleter_team)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DataDeletionGate {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DataDeletionGate {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
