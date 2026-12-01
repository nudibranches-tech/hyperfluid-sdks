// this file is @generated

#[derive(Clone, Debug, Default, PartialEq)]
pub struct DecideAccessRequestBody {
    /// An optional note kept with the approval, at most 2000 characters.
    pub comment: Option<Option<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DecideAccessRequestBody {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            comment: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `comment`.
    #[must_use]
    pub fn comment(mut self, comment: impl Into<String>) -> Self {
        self.comment = Some(Some(comment.into()));
        self
    }

    /// Sends `comment` as `null`, clearing it.
    #[must_use]
    pub fn clear_comment(mut self) -> Self {
        self.comment = Some(None);
        self
    }
}

impl crate::models::codec::Decode for DecideAccessRequestBody {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("comment")?;
        let rest = fields.rest()?;
        Ok(Self {
            comment: field_0,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for DecideAccessRequestBody {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "comment", &self.comment)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for DecideAccessRequestBody {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for DecideAccessRequestBody {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
