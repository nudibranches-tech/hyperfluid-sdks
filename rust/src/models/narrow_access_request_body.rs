// this file is @generated
use super::permission_request::PermissionRequest;

#[derive(Clone, Debug, PartialEq)]
pub struct NarrowAccessRequestBody {
    /// Why it is approved for less, 1 to 2000 characters. Kept with the
    /// approval and shown to the requester.
    pub comment: String,

    /// The `impact_hash` of the impact you read for this request
    /// (`GET .../impact`). The decision is refused with `IMPACT_CHANGED` when
    /// the request, or what approving it would do, is no longer what it was.
    /// The impact of the request as it stands, not of the narrower value.
    pub impact_hash: Option<Option<String>>,

    pub payload: PermissionRequest,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl NarrowAccessRequestBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(comment: impl Into<String>, payload: PermissionRequest) -> Self {
        Self {
            comment: comment.into(),
            impact_hash: None,
            payload,
            extra: serde_json::Map::new(),
        }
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

impl crate::models::codec::Decode for NarrowAccessRequestBody {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("comment")?;
        let field_1 = fields.nullable("impact_hash")?;
        let field_2 = fields.required("payload")?;
        let rest = fields.rest()?;
        Ok(Self {
            comment: field_0,
            impact_hash: field_1,
            payload: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for NarrowAccessRequestBody {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("comment", &self.comment)?;
        crate::models::codec::put_some(out, "impact_hash", &self.impact_hash)?;
        out.put("payload", &self.payload)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for NarrowAccessRequestBody {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for NarrowAccessRequestBody {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
