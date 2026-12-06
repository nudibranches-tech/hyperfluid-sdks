// this file is @generated

#[derive(Clone, Debug, Default, PartialEq)]
pub struct DecideAccessRequestBody {
    /// An optional note kept with the approval, at most 2000 characters.
    pub comment: Option<Option<String>>,

    /// The `impact_hash` of the impact you read for this request
    /// (`GET .../impact`). The decision is refused with `IMPACT_CHANGED` when
    /// the request, or what approving it would do, is no longer what it was.
    /// Required for a request for access; a request of another kind has no
    /// impact and ignores it.
    pub impact_hash: Option<Option<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl DecideAccessRequestBody {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            comment: None,
            impact_hash: None,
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

    /// Sets `impact_hash`.
    #[must_use]
    pub fn impact_hash(mut self, impact_hash: impl Into<String>) -> Self {
        self.impact_hash = Some(Some(impact_hash.into()));
        self
    }

    /// Sends `impact_hash` as `null`, clearing it.
    #[must_use]
    pub fn clear_impact_hash(mut self) -> Self {
        self.impact_hash = Some(None);
        self
    }
}

impl crate::models::codec::Decode for DecideAccessRequestBody {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("comment")?;
        let field_1 = fields.nullable("impact_hash")?;
        let rest = fields.rest()?;
        Ok(Self {
            comment: field_0,
            impact_hash: field_1,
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
        crate::models::codec::put_some(out, "impact_hash", &self.impact_hash)?;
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
