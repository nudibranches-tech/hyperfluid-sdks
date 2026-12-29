// this file is @generated

/// The rules to change; an absent field is left as it is. Written in dependency order, each
/// change recorded in the organization's audit log.
#[derive(Clone, Debug, Default, PartialEq)]
pub struct SetInferenceRulesBody {
    pub client_tags: Option<Option<bool>>,

    /// Can be turned on only while overflow to the federation is on after the save.
    pub overflow_external: Option<Option<bool>>,

    pub overflow_federation: Option<Option<bool>>,

    /// The whole list. New names come from the platform vocabulary; the platform's own
    /// certifications stay.
    pub required_certifications: Option<Option<Vec<String>>>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl SetInferenceRulesBody {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            client_tags: None,
            overflow_external: None,
            overflow_federation: None,
            required_certifications: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `client_tags`.
    #[must_use]
    pub fn client_tags(mut self, client_tags: impl Into<bool>) -> Self {
        self.client_tags = Some(Some(client_tags.into()));
        self
    }

    /// Sends `client_tags` as `null`, clearing it.
    #[must_use]
    pub fn clear_client_tags(mut self) -> Self {
        self.client_tags = Some(None);
        self
    }

    /// Sets `overflow_external`.
    #[must_use]
    pub fn overflow_external(mut self, overflow_external: impl Into<bool>) -> Self {
        self.overflow_external = Some(Some(overflow_external.into()));
        self
    }

    /// Sends `overflow_external` as `null`, clearing it.
    #[must_use]
    pub fn clear_overflow_external(mut self) -> Self {
        self.overflow_external = Some(None);
        self
    }

    /// Sets `overflow_federation`.
    #[must_use]
    pub fn overflow_federation(mut self, overflow_federation: impl Into<bool>) -> Self {
        self.overflow_federation = Some(Some(overflow_federation.into()));
        self
    }

    /// Sends `overflow_federation` as `null`, clearing it.
    #[must_use]
    pub fn clear_overflow_federation(mut self) -> Self {
        self.overflow_federation = Some(None);
        self
    }

    /// Sets `required_certifications`.
    #[must_use]
    pub fn required_certifications(
        mut self,
        required_certifications: impl Into<Vec<String>>,
    ) -> Self {
        self.required_certifications = Some(Some(required_certifications.into()));
        self
    }

    /// Sends `required_certifications` as `null`, clearing it.
    #[must_use]
    pub fn clear_required_certifications(mut self) -> Self {
        self.required_certifications = Some(None);
        self
    }
}

impl crate::models::codec::Decode for SetInferenceRulesBody {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.nullable("client_tags")?;
        let field_1 = fields.nullable("overflow_external")?;
        let field_2 = fields.nullable("overflow_federation")?;
        let field_3 = fields.nullable("required_certifications")?;
        let rest = fields.rest()?;
        Ok(Self {
            client_tags: field_0,
            overflow_external: field_1,
            overflow_federation: field_2,
            required_certifications: field_3,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for SetInferenceRulesBody {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "client_tags", &self.client_tags)?;
        crate::models::codec::put_some(out, "overflow_external", &self.overflow_external)?;
        crate::models::codec::put_some(out, "overflow_federation", &self.overflow_federation)?;
        crate::models::codec::put_some(
            out,
            "required_certifications",
            &self.required_certifications,
        )?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for SetInferenceRulesBody {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for SetInferenceRulesBody {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
