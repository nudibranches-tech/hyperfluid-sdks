// this file is @generated
use serde::{Deserialize, Deserializer, Serialize, Serializer};

use super::{
    update_pipeline_config_request_g_drive_variant::UpdatePipelineConfigRequestGDriveVariant,
    update_pipeline_config_request_share_point_variant::UpdatePipelineConfigRequestSharePointVariant,
};
use crate::models::codec;

/// Discriminated union for pipeline *config update* requests.
///
/// Deliberately not every [`CreatePipelineRequestV2`] variant: it only grows a
/// case once an editor for that pipeline type exists, so the exhaustive
/// `match` this type's methods use can never silently no-op a variant nobody
/// wired up yet. SharePoint and GDrive are the same pipeline shape with a
/// different source (see the doc comment on `create_sharepoint_pipeline_crd`),
/// so they arrived together; other pipeline types stay editable only through
/// [`UpdatePipelineRequest`]'s `suspend`/`max_duration_minutes` until they get
/// their own editor.
///
/// Variants are told apart by `type`.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub enum UpdatePipelineConfigRequest {
    SharePoint(UpdatePipelineConfigRequestSharePointVariant),
    GDrive(UpdatePipelineConfigRequestGDriveVariant),
    /// A variant this version of the SDK does not know yet, as received.
    Unknown(serde_json::Value),
}

impl UpdatePipelineConfigRequest {
    /// The `type` value of this variant.
    #[must_use]
    pub fn tag(&self) -> Option<&str> {
        match self {
            Self::SharePoint(_) => Some("share_point"),
            Self::GDrive(_) => Some("g_drive"),
            Self::Unknown(value) => value.get("type")?.as_str(),
        }
    }
}

impl From<UpdatePipelineConfigRequestSharePointVariant> for UpdatePipelineConfigRequest {
    fn from(value: UpdatePipelineConfigRequestSharePointVariant) -> Self {
        Self::SharePoint(value)
    }
}

impl From<UpdatePipelineConfigRequestGDriveVariant> for UpdatePipelineConfigRequest {
    fn from(value: UpdatePipelineConfigRequestGDriveVariant) -> Self {
        Self::GDrive(value)
    }
}

impl Serialize for UpdatePipelineConfigRequest {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        match self {
            Self::SharePoint(value) => {
                codec::internally_tagged(serializer, "type", "share_point", value)
            }
            Self::GDrive(value) => codec::internally_tagged(serializer, "type", "g_drive", value),
            Self::Unknown(value) => value.serialize(serializer),
        }
    }
}

impl<'de> Deserialize<'de> for UpdatePipelineConfigRequest {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        let (tag, value) = codec::split_tag(deserializer, "type")?;
        Ok(match tag.as_str() {
            "share_point" => Self::SharePoint(codec::from_value(value)?),
            "g_drive" => Self::GDrive(codec::from_value(value)?),
            _ => Self::Unknown(value),
        })
    }
}
