// this file is @generated
use super::{finding_filter::FindingFilter, network_condition::NetworkCondition};

#[derive(Clone, Debug, Default, PartialEq)]
pub struct RuleConditions {
    pub findings: Option<FindingFilter>,

    /// At least this many findings must count (default 1).
    pub min_matches: Option<i32>,

    pub network: Option<NetworkCondition>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl RuleConditions {
    /// Creates a value with every field unset.
    #[must_use]
    pub fn new() -> Self {
        Self {
            findings: None,
            min_matches: None,
            network: None,
            extra: serde_json::Map::new(),
        }
    }

    /// Sets `findings`.
    #[must_use]
    pub fn findings(mut self, findings: impl Into<FindingFilter>) -> Self {
        self.findings = Some(findings.into());
        self
    }

    /// Sets `min_matches`.
    #[must_use]
    pub fn min_matches(mut self, min_matches: impl Into<i32>) -> Self {
        self.min_matches = Some(min_matches.into());
        self
    }

    /// Sets `network`.
    #[must_use]
    pub fn network(mut self, network: impl Into<NetworkCondition>) -> Self {
        self.network = Some(network.into());
        self
    }
}

impl crate::models::codec::Decode for RuleConditions {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("findings")?;
        let field_1 = fields.optional("min_matches")?;
        let field_2 = fields.optional("network")?;
        let rest = fields.rest()?;
        Ok(Self {
            findings: field_0,
            min_matches: field_1,
            network: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for RuleConditions {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "findings", &self.findings)?;
        crate::models::codec::put_some(out, "min_matches", &self.min_matches)?;
        crate::models::codec::put_some(out, "network", &self.network)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for RuleConditions {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for RuleConditions {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
