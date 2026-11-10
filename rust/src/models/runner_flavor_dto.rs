// this file is @generated
use serde::{Deserialize, Deserializer, Serialize, Serializer};

use super::{
    runner_flavor_dto_c2_variant::RunnerFlavorDtoC2Variant,
    runner_flavor_dto_c3_variant::RunnerFlavorDtoC3Variant,
    runner_flavor_dto_c4_variant::RunnerFlavorDtoC4Variant,
    runner_flavor_dto_c8_variant::RunnerFlavorDtoC8Variant,
    runner_flavor_dto_custom_variant::RunnerFlavorDtoCustomVariant,
    runner_flavor_dto_l_variant::RunnerFlavorDtoLVariant,
    runner_flavor_dto_m_variant::RunnerFlavorDtoMVariant,
    runner_flavor_dto_s_variant::RunnerFlavorDtoSVariant,
    runner_flavor_dto_xl_variant::RunnerFlavorDtoXlVariant,
};
use crate::models::codec;

/// A runner's size: one of the named rungs, or `custom` with explicit
/// quantities. The named rungs' cpu/memory/disk are published by
/// `GET /api/v1/ci/runner-flavors`, together with the bounds a custom size
/// must fit in.
///
/// Variants are told apart by `kind`.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub enum RunnerFlavorDto {
    S(RunnerFlavorDtoSVariant),
    M(RunnerFlavorDtoMVariant),
    L(RunnerFlavorDtoLVariant),
    Xl(RunnerFlavorDtoXlVariant),
    C2(RunnerFlavorDtoC2Variant),
    C3(RunnerFlavorDtoC3Variant),
    C4(RunnerFlavorDtoC4Variant),
    C8(RunnerFlavorDtoC8Variant),
    Custom(RunnerFlavorDtoCustomVariant),
    /// A variant this version of the SDK does not know yet, as received.
    Unknown(serde_json::Value),
}

impl RunnerFlavorDto {
    /// The `kind` value of this variant.
    #[must_use]
    pub fn tag(&self) -> Option<&str> {
        match self {
            Self::S(_) => Some("s"),
            Self::M(_) => Some("m"),
            Self::L(_) => Some("l"),
            Self::Xl(_) => Some("xl"),
            Self::C2(_) => Some("c2"),
            Self::C3(_) => Some("c3"),
            Self::C4(_) => Some("c4"),
            Self::C8(_) => Some("c8"),
            Self::Custom(_) => Some("custom"),
            Self::Unknown(value) => value.get("kind")?.as_str(),
        }
    }
}

impl From<RunnerFlavorDtoSVariant> for RunnerFlavorDto {
    fn from(value: RunnerFlavorDtoSVariant) -> Self {
        Self::S(value)
    }
}

impl From<RunnerFlavorDtoMVariant> for RunnerFlavorDto {
    fn from(value: RunnerFlavorDtoMVariant) -> Self {
        Self::M(value)
    }
}

impl From<RunnerFlavorDtoLVariant> for RunnerFlavorDto {
    fn from(value: RunnerFlavorDtoLVariant) -> Self {
        Self::L(value)
    }
}

impl From<RunnerFlavorDtoXlVariant> for RunnerFlavorDto {
    fn from(value: RunnerFlavorDtoXlVariant) -> Self {
        Self::Xl(value)
    }
}

impl From<RunnerFlavorDtoC2Variant> for RunnerFlavorDto {
    fn from(value: RunnerFlavorDtoC2Variant) -> Self {
        Self::C2(value)
    }
}

impl From<RunnerFlavorDtoC3Variant> for RunnerFlavorDto {
    fn from(value: RunnerFlavorDtoC3Variant) -> Self {
        Self::C3(value)
    }
}

impl From<RunnerFlavorDtoC4Variant> for RunnerFlavorDto {
    fn from(value: RunnerFlavorDtoC4Variant) -> Self {
        Self::C4(value)
    }
}

impl From<RunnerFlavorDtoC8Variant> for RunnerFlavorDto {
    fn from(value: RunnerFlavorDtoC8Variant) -> Self {
        Self::C8(value)
    }
}

impl From<RunnerFlavorDtoCustomVariant> for RunnerFlavorDto {
    fn from(value: RunnerFlavorDtoCustomVariant) -> Self {
        Self::Custom(value)
    }
}

impl Serialize for RunnerFlavorDto {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        match self {
            Self::S(value) => codec::internally_tagged(serializer, "kind", "s", value),
            Self::M(value) => codec::internally_tagged(serializer, "kind", "m", value),
            Self::L(value) => codec::internally_tagged(serializer, "kind", "l", value),
            Self::Xl(value) => codec::internally_tagged(serializer, "kind", "xl", value),
            Self::C2(value) => codec::internally_tagged(serializer, "kind", "c2", value),
            Self::C3(value) => codec::internally_tagged(serializer, "kind", "c3", value),
            Self::C4(value) => codec::internally_tagged(serializer, "kind", "c4", value),
            Self::C8(value) => codec::internally_tagged(serializer, "kind", "c8", value),
            Self::Custom(value) => codec::internally_tagged(serializer, "kind", "custom", value),
            Self::Unknown(value) => value.serialize(serializer),
        }
    }
}

impl<'de> Deserialize<'de> for RunnerFlavorDto {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        let (tag, value) = codec::split_tag(deserializer, "kind")?;
        Ok(match tag.as_str() {
            "s" => Self::S(codec::from_value(value)?),
            "m" => Self::M(codec::from_value(value)?),
            "l" => Self::L(codec::from_value(value)?),
            "xl" => Self::Xl(codec::from_value(value)?),
            "c2" => Self::C2(codec::from_value(value)?),
            "c3" => Self::C3(codec::from_value(value)?),
            "c4" => Self::C4(codec::from_value(value)?),
            "c8" => Self::C8(codec::from_value(value)?),
            "custom" => Self::Custom(codec::from_value(value)?),
            _ => Self::Unknown(value),
        })
    }
}
