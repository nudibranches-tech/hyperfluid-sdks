// this file is @generated
use serde::{Deserialize, Deserializer, Serialize, Serializer};

use super::{
    verdict_evidence_catalogue_sweep_variant::VerdictEvidenceCatalogueSweepVariant,
    verdict_evidence_looping_agent_variant::VerdictEvidenceLoopingAgentVariant,
};
use crate::models::codec;

/// What a detector saw. Counts, the window and query fingerprint hashes only:
/// never SQL text and never table names.
///
/// Variants are told apart by `rule`.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub enum VerdictEvidence {
    LoopingAgent(VerdictEvidenceLoopingAgentVariant),
    CatalogueSweep(VerdictEvidenceCatalogueSweepVariant),
    /// A variant this version of the SDK does not know yet, as received.
    Unknown(serde_json::Value),
}

impl VerdictEvidence {
    /// The `rule` value of this variant.
    #[must_use]
    pub fn tag(&self) -> Option<&str> {
        match self {
            Self::LoopingAgent(_) => Some("looping_agent"),
            Self::CatalogueSweep(_) => Some("catalogue_sweep"),
            Self::Unknown(value) => value.get("rule")?.as_str(),
        }
    }
}

impl From<VerdictEvidenceLoopingAgentVariant> for VerdictEvidence {
    fn from(value: VerdictEvidenceLoopingAgentVariant) -> Self {
        Self::LoopingAgent(value)
    }
}

impl From<VerdictEvidenceCatalogueSweepVariant> for VerdictEvidence {
    fn from(value: VerdictEvidenceCatalogueSweepVariant) -> Self {
        Self::CatalogueSweep(value)
    }
}

impl Serialize for VerdictEvidence {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        match self {
            Self::LoopingAgent(value) => {
                codec::internally_tagged(serializer, "rule", "looping_agent", value)
            }
            Self::CatalogueSweep(value) => {
                codec::internally_tagged(serializer, "rule", "catalogue_sweep", value)
            }
            Self::Unknown(value) => value.serialize(serializer),
        }
    }
}

impl<'de> Deserialize<'de> for VerdictEvidence {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        let (tag, value) = codec::split_tag(deserializer, "rule")?;
        Ok(match tag.as_str() {
            "looping_agent" => Self::LoopingAgent(codec::from_value(value)?),
            "catalogue_sweep" => Self::CatalogueSweep(codec::from_value(value)?),
            _ => Self::Unknown(value),
        })
    }
}
