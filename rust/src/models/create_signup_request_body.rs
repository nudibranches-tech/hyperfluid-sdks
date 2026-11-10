// this file is @generated
use super::{
    intended_use::IntendedUse, requested_size::RequestedSize, requester_kind::RequesterKind,
};

#[derive(Clone, Debug, PartialEq)]
pub struct CreateSignupRequestBody {
    pub email: String,

    pub intended_use: IntendedUse,

    /// Company/institution name; expected (but not strictly required) when
    /// `requester_kind` isn't `personal`.
    pub organization_name: Option<Option<String>>,

    pub requested_size: RequestedSize,

    pub requester_kind: RequesterKind,

    pub use_case: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateSignupRequestBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        email: impl Into<String>,
        intended_use: impl Into<IntendedUse>,
        requested_size: impl Into<RequestedSize>,
        requester_kind: impl Into<RequesterKind>,
        use_case: impl Into<String>,
    ) -> Self {
        Self {
            email: email.into(),
            intended_use: intended_use.into(),
            organization_name: None,
            requested_size: requested_size.into(),
            requester_kind: requester_kind.into(),
            use_case: use_case.into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `organization_name`.
    #[must_use]
    pub fn organization_name(mut self, organization_name: impl Into<String>) -> Self {
        self.organization_name = Some(Some(organization_name.into()));
        self
    }

    /// Sends `organization_name` as `null`, clearing it.
    #[must_use]
    pub fn clear_organization_name(mut self) -> Self {
        self.organization_name = Some(None);
        self
    }
}

impl crate::models::codec::Decode for CreateSignupRequestBody {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("email")?;
        let field_1 = fields.required("intended_use")?;
        let field_2 = fields.nullable("organization_name")?;
        let field_3 = fields.required("requested_size")?;
        let field_4 = fields.required("requester_kind")?;
        let field_5 = fields.required("use_case")?;
        let rest = fields.rest()?;
        Ok(Self {
            email: field_0,
            intended_use: field_1,
            organization_name: field_2,
            requested_size: field_3,
            requester_kind: field_4,
            use_case: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for CreateSignupRequestBody {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("email", &self.email)?;
        out.put("intended_use", &self.intended_use)?;
        crate::models::codec::put_some(out, "organization_name", &self.organization_name)?;
        out.put("requested_size", &self.requested_size)?;
        out.put("requester_kind", &self.requester_kind)?;
        out.put("use_case", &self.use_case)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for CreateSignupRequestBody {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for CreateSignupRequestBody {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
