// this file is @generated

#[derive(Clone, Debug, Default, PartialEq)]
#[non_exhaustive]
pub struct ApiErrorBody {
    /// The refusal's stable code, usually a SCREAMING_SNAKE_CASE string
    pub code: Option<serde_json::Value>,

    /// The reason, on a surface that answers `{"error":{"type","message"}}` or `{"error":".."}`
    pub error: Option<serde_json::Value>,

    /// Validation detail of a 422: a string or a map of field errors
    pub errors: Option<serde_json::Value>,

    pub message: Option<String>,

    pub organization_id: Option<String>,

    pub organization_wide: Option<bool>,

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
            code: None,
            error: None,
            errors: None,
            message: None,
            organization_id: None,
            organization_wide: None,
            required_permission: None,
            resource: None,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ApiErrorBody {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("code")?;
        let field_1 = fields.optional("error")?;
        let field_2 = fields.optional("errors")?;
        let field_3 = fields.optional("message")?;
        let field_4 = fields.optional("organization_id")?;
        let field_5 = fields.optional("organization_wide")?;
        let field_6 = fields.optional("required_permission")?;
        let field_7 = fields.optional("resource")?;
        let rest = fields.rest()?;
        Ok(Self {
            code: field_0,
            error: field_1,
            errors: field_2,
            message: field_3,
            organization_id: field_4,
            organization_wide: field_5,
            required_permission: field_6,
            resource: field_7,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ApiErrorBody {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "code", &self.code)?;
        crate::models::codec::put_some(out, "error", &self.error)?;
        crate::models::codec::put_some(out, "errors", &self.errors)?;
        crate::models::codec::put_some(out, "message", &self.message)?;
        crate::models::codec::put_some(out, "organization_id", &self.organization_id)?;
        crate::models::codec::put_some(out, "organization_wide", &self.organization_wide)?;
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
