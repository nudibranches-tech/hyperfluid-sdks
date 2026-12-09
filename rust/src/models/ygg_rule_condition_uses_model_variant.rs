// this file is @generated

/// The app uses an AI model; with `external_only`, only a model of an outside provider counts.
#[derive(Clone, Debug, PartialEq)]
pub struct YggRuleConditionUsesModelVariant {
    pub external_only: Option<bool>,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl YggRuleConditionUsesModelVariant {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            external_only: None,
            r#type: "uses_model".into(),
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `external_only`.
    #[must_use]
    pub fn external_only(mut self, external_only: impl Into<bool>) -> Self {
        self.external_only = Some(external_only.into());
        self
    }
}

impl crate::models::codec::Decode for YggRuleConditionUsesModelVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("external_only")?;
        let field_1 = fields.required("type")?;
        let rest = fields.rest()?;
        Ok(Self {
            external_only: field_0,
            r#type: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for YggRuleConditionUsesModelVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "external_only", &self.external_only)?;
        out.put("type", &self.r#type)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for YggRuleConditionUsesModelVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for YggRuleConditionUsesModelVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}

/// Sets `type` to `uses_model`.
impl Default for YggRuleConditionUsesModelVariant {
    fn default() -> Self {
        Self {
            external_only: Default::default(),
            r#type: "uses_model".into(),
            extra: serde_json::Map::new(),
        }
    }
}
