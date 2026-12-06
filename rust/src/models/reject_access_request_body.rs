// this file is @generated
use super::permission_request::PermissionRequest;

#[derive(Clone, Debug, PartialEq)]
pub struct RejectAccessRequestBody {
    /// The `impact_hash` of the impact you read for this request
    /// (`GET .../impact`). The decision is refused with `IMPACT_CHANGED` when
    /// the request, or what approving it would do, is no longer what it was.
    /// Optional: rejecting is safe on a changed request, but a digest that is
    /// sent is checked.
    pub impact_hash: Option<Option<String>>,

    /// Why it is rejected, 1 to 2000 characters. Shown to the requester.
    pub reason: String,

    pub suggestion: Option<Option<PermissionRequest>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RejectAccessRequestBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(reason: impl Into<String>) -> Self {
        Self {
            impact_hash: None,
            reason: reason.into(),
            suggestion: None,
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

    /// Sets `suggestion`.
    #[must_use]
    pub fn suggestion(mut self, suggestion: impl Into<PermissionRequest>) -> Self {
        self.suggestion = Some(Some(suggestion.into()));
        self
    }

    /// Sends `suggestion` as `null`, clearing it.
    #[must_use]
    pub fn clear_suggestion(mut self) -> Self {
        self.suggestion = Some(None);
        self
    }
}

impl crate::models::codec::Decode for RejectAccessRequestBody {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("impact_hash")?;
        let field_1 = fields.required("reason")?;
        let field_2 = fields.nullable("suggestion")?;
        let rest = fields.rest()?;
        Ok(Self {
            impact_hash: field_0,
            reason: field_1,
            suggestion: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for RejectAccessRequestBody {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "impact_hash", &self.impact_hash)?;
        out.put("reason", &self.reason)?;
        crate::models::codec::put_some(out, "suggestion", &self.suggestion)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RejectAccessRequestBody {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RejectAccessRequestBody {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
