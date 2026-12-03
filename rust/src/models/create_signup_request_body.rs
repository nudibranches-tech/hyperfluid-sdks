// this file is @generated

/// The answers of the public signup form, checked against the signup page
/// settings: a required field must be answered, an optional one may be left
/// out, and a hidden one is ignored.
#[derive(Clone, Debug, PartialEq)]
pub struct CreateSignupRequestBody {
    pub email: String,

    /// The `key` of one of the "trial use" options the settings offer.
    pub intended_use: Option<Option<String>>,

    /// Required (at most 128 characters) when the chosen requester kind asks
    /// for an organization name; ignored otherwise.
    pub organization_name: Option<Option<String>>,

    /// The `key` of one of the size options the signup page settings offer.
    pub requested_size: String,

    /// The `key` of one of the "signing up as" options the settings offer.
    pub requester_kind: Option<Option<String>>,

    /// At most 2000 characters.
    pub use_case: Option<Option<String>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl CreateSignupRequestBody {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(email: impl Into<String>, requested_size: impl Into<String>) -> Self {
        Self {
            email: email.into(),
            intended_use: None,
            organization_name: None,
            requested_size: requested_size.into(),
            requester_kind: None,
            use_case: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `intended_use`.
    #[must_use]
    pub fn intended_use(mut self, intended_use: impl Into<String>) -> Self {
        self.intended_use = Some(Some(intended_use.into()));
        self
    }

    /// Sends `intended_use` as `null`, clearing it.
    #[must_use]
    pub fn clear_intended_use(mut self) -> Self {
        self.intended_use = Some(None);
        self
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

    /// Sets `requester_kind`.
    #[must_use]
    pub fn requester_kind(mut self, requester_kind: impl Into<String>) -> Self {
        self.requester_kind = Some(Some(requester_kind.into()));
        self
    }

    /// Sends `requester_kind` as `null`, clearing it.
    #[must_use]
    pub fn clear_requester_kind(mut self) -> Self {
        self.requester_kind = Some(None);
        self
    }

    /// Sets `use_case`.
    #[must_use]
    pub fn use_case(mut self, use_case: impl Into<String>) -> Self {
        self.use_case = Some(Some(use_case.into()));
        self
    }

    /// Sends `use_case` as `null`, clearing it.
    #[must_use]
    pub fn clear_use_case(mut self) -> Self {
        self.use_case = Some(None);
        self
    }
}

impl crate::models::codec::Decode for CreateSignupRequestBody {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("email")?;
        let field_1 = fields.nullable("intended_use")?;
        let field_2 = fields.nullable("organization_name")?;
        let field_3 = fields.required("requested_size")?;
        let field_4 = fields.nullable("requester_kind")?;
        let field_5 = fields.nullable("use_case")?;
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
        crate::models::codec::put_some(out, "intended_use", &self.intended_use)?;
        crate::models::codec::put_some(out, "organization_name", &self.organization_name)?;
        out.put("requested_size", &self.requested_size)?;
        crate::models::codec::put_some(out, "requester_kind", &self.requester_kind)?;
        crate::models::codec::put_some(out, "use_case", &self.use_case)?;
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
