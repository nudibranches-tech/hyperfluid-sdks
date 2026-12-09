// this file is @generated

/// Runs the AI Tasks of the Change's Plan.
#[derive(Clone, Debug, Default, PartialEq)]
pub struct BuildRequest {
    /// A note for the Builder, the last paragraph of its prompt.
    pub note: Option<Option<String>>,

    /// Only these Tasks; all the AI Tasks still to do when absent (in dependency order, one run).
    pub task_keys: Option<Option<Vec<String>>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl BuildRequest {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            note: None,
            task_keys: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `note`.
    #[must_use]
    pub fn note(mut self, note: impl Into<String>) -> Self {
        self.note = Some(Some(note.into()));
        self
    }

    /// Sends `note` as `null`, clearing it.
    #[must_use]
    pub fn clear_note(mut self) -> Self {
        self.note = Some(None);
        self
    }

    /// Sets `task_keys`.
    #[must_use]
    pub fn task_keys(mut self, task_keys: impl Into<Vec<String>>) -> Self {
        self.task_keys = Some(Some(task_keys.into()));
        self
    }

    /// Sends `task_keys` as `null`, clearing it.
    #[must_use]
    pub fn clear_task_keys(mut self) -> Self {
        self.task_keys = Some(None);
        self
    }
}

impl crate::models::codec::Decode for BuildRequest {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("note")?;
        let field_1 = fields.nullable("task_keys")?;
        let rest = fields.rest()?;
        Ok(Self {
            note: field_0,
            task_keys: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for BuildRequest {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "note", &self.note)?;
        crate::models::codec::put_some(out, "task_keys", &self.task_keys)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for BuildRequest {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for BuildRequest {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
