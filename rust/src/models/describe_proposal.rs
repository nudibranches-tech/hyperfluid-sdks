// this file is @generated
use serde::{Deserialize, Deserializer, Serialize, Serializer};

use super::{
    describe_proposal_interface_variant::DescribeProposalInterfaceVariant,
    describe_proposal_item_variant::DescribeProposalItemVariant,
    describe_proposal_part_variant::DescribeProposalPartVariant,
};
use crate::models::codec;

/// What keeping a proposal writes.
///
/// Variants are told apart by `type`.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub enum DescribeProposal {
    Item(DescribeProposalItemVariant),
    Part(DescribeProposalPartVariant),
    Interface(DescribeProposalInterfaceVariant),
    /// A variant this version of the SDK does not know yet, as received.
    Unknown(serde_json::Value),
}

impl DescribeProposal {
    /// The `type` value of this variant.
    #[must_use]
    pub fn tag(&self) -> Option<&str> {
        match self {
            Self::Item(_) => Some("item"),
            Self::Part(_) => Some("part"),
            Self::Interface(_) => Some("interface"),
            Self::Unknown(value) => value.get("type")?.as_str(),
        }
    }
}

impl From<DescribeProposalItemVariant> for DescribeProposal {
    fn from(value: DescribeProposalItemVariant) -> Self {
        Self::Item(value)
    }
}

impl From<DescribeProposalPartVariant> for DescribeProposal {
    fn from(value: DescribeProposalPartVariant) -> Self {
        Self::Part(value)
    }
}

impl From<DescribeProposalInterfaceVariant> for DescribeProposal {
    fn from(value: DescribeProposalInterfaceVariant) -> Self {
        Self::Interface(value)
    }
}

impl Serialize for DescribeProposal {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        match self {
            Self::Item(value) => codec::internally_tagged(serializer, "type", "item", value),
            Self::Part(value) => codec::internally_tagged(serializer, "type", "part", value),
            Self::Interface(value) => {
                codec::internally_tagged(serializer, "type", "interface", value)
            }
            Self::Unknown(value) => value.serialize(serializer),
        }
    }
}

impl<'de> Deserialize<'de> for DescribeProposal {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        let (tag, value) = codec::split_tag(deserializer, "type")?;
        Ok(match tag.as_str() {
            "item" => Self::Item(codec::from_value(value)?),
            "part" => Self::Part(codec::from_value(value)?),
            "interface" => Self::Interface(codec::from_value(value)?),
            _ => Self::Unknown(value),
        })
    }
}
