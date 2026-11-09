// this file is @generated

#[derive(Clone, Debug, Default, PartialEq)]
#[non_exhaustive]
pub struct ApiErrorBody {
    /// The reason, on a surface that answers `{"error":{"type","message"}}` or `{"error":".."}`
    pub error: Option<serde_json::Value>,

    /// Validation detail of a 422: a string or a map of field errors
    pub errors: Option<serde_json::Value>,

    pub message: Option<String>,

    pub organization_id: Option<String>,

    pub required_permission: Option<String>,

    pub resource: Option<String>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ApiErrorBody {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            error: None,
            errors: None,
            message: None,
            organization_id: None,
            required_permission: None,
            resource: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ApiErrorBody {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("error")?;
        let field_1 = fields.optional("errors")?;
        let field_2 = fields.optional("message")?;
        let field_3 = fields.optional("organization_id")?;
        let field_4 = fields.optional("required_permission")?;
        let field_5 = fields.optional("resource")?;
        let rest = fields.rest()?;
        Ok(Self {
            error: field_0,
            errors: field_1,
            message: field_2,
            organization_id: field_3,
            required_permission: field_4,
            resource: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ApiErrorBody {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "error", &self.error)?;
        crate::models::codec::put_some(out, "errors", &self.errors)?;
        crate::models::codec::put_some(out, "message", &self.message)?;
        crate::models::codec::put_some(out, "organization_id", &self.organization_id)?;
        crate::models::codec::put_some(out, "required_permission", &self.required_permission)?;
        crate::models::codec::put_some(out, "resource", &self.resource)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ApiErrorBody {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ApiErrorBody {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
