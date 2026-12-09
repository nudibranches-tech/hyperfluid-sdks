// this file is @generated

/// The monthly ceiling of the app's model keys, in Production, is above this many credits.
#[derive(Clone, Debug, PartialEq)]
pub struct YggRuleConditionOverBudgetVariant {
    pub monthly_credits: i64,

    pub r#type: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl YggRuleConditionOverBudgetVariant {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(monthly_credits: i64) -> Self {
        Self {
            monthly_credits,
            r#type: "over_budget".into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for YggRuleConditionOverBudgetVariant {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("monthly_credits")?;
        let field_1 = fields.required("type")?;
        let rest = fields.rest()?;
        Ok(Self {
            monthly_credits: field_0,
            r#type: field_1,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for YggRuleConditionOverBudgetVariant {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("monthly_credits", &self.monthly_credits)?;
        out.put("type", &self.r#type)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for YggRuleConditionOverBudgetVariant {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for YggRuleConditionOverBudgetVariant {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
