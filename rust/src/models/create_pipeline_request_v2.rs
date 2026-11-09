// this file is @generated
use serde::{Deserialize, Deserializer, Serialize, Serializer};

use super::{
    create_pipeline_request_v2_context_enricher_variant::CreatePipelineRequestV2ContextEnricherVariant,
    create_pipeline_request_v2_copy_variant::CreatePipelineRequestV2CopyVariant,
    create_pipeline_request_v2_decision_scan_variant::CreatePipelineRequestV2DecisionScanVariant,
    create_pipeline_request_v2_file_router_variant::CreatePipelineRequestV2FileRouterVariant,
    create_pipeline_request_v2_file_sorter_variant::CreatePipelineRequestV2FileSorterVariant,
    create_pipeline_request_v2_inbound_email_variant::CreatePipelineRequestV2InboundEmailVariant,
    create_pipeline_request_v2_open_data_variant::CreatePipelineRequestV2OpenDataVariant,
    create_pipeline_request_v2_page_splitter_variant::CreatePipelineRequestV2PageSplitterVariant,
    create_pipeline_request_v2_share_point_variant::CreatePipelineRequestV2SharePointVariant,
    create_pipeline_request_v2_trino_variant::CreatePipelineRequestV2TrinoVariant,
    create_pipeline_request_v2g_drive_variant::CreatePipelineRequestV2gDriveVariant,
    create_pipeline_request_v2s3_copy_variant::CreatePipelineRequestV2s3CopyVariant,
};
use crate::models::codec;

/// Discriminated union for pipeline creation requests
///
/// Variants are told apart by `type`.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub enum CreatePipelineRequestV2 {
    FileSorter(CreatePipelineRequestV2FileSorterVariant),
    Trino(CreatePipelineRequestV2TrinoVariant),
    FileRouter(CreatePipelineRequestV2FileRouterVariant),
    Copy(CreatePipelineRequestV2CopyVariant),
    S3Copy(CreatePipelineRequestV2s3CopyVariant),
    PageSplitter(CreatePipelineRequestV2PageSplitterVariant),
    ContextEnricher(CreatePipelineRequestV2ContextEnricherVariant),
    GDrive(CreatePipelineRequestV2gDriveVariant),
    InboundEmail(CreatePipelineRequestV2InboundEmailVariant),
    OpenData(CreatePipelineRequestV2OpenDataVariant),
    SharePoint(CreatePipelineRequestV2SharePointVariant),
    DecisionScan(CreatePipelineRequestV2DecisionScanVariant),
    /// A variant this version of the SDK does not know yet, as received.
    Unknown(serde_json::Value),
}

impl CreatePipelineRequestV2 {
    /// The `type` value of this variant.
    #[must_use]
    pub fn tag(&self) -> Option<&str> {
        match self {
            Self::FileSorter(_) => Some("file_sorter"),
            Self::Trino(_) => Some("trino"),
            Self::FileRouter(_) => Some("file_router"),
            Self::Copy(_) => Some("copy"),
            Self::S3Copy(_) => Some("s3_copy"),
            Self::PageSplitter(_) => Some("page_splitter"),
            Self::ContextEnricher(_) => Some("context_enricher"),
            Self::GDrive(_) => Some("g_drive"),
            Self::InboundEmail(_) => Some("inbound_email"),
            Self::OpenData(_) => Some("open_data"),
            Self::SharePoint(_) => Some("share_point"),
            Self::DecisionScan(_) => Some("decision_scan"),
            Self::Unknown(value) => value.get("type")?.as_str(),
        }
    }
}

impl From<CreatePipelineRequestV2FileSorterVariant> for CreatePipelineRequestV2 {
    fn from(value: CreatePipelineRequestV2FileSorterVariant) -> Self {
        Self::FileSorter(value)
    }
}

impl From<CreatePipelineRequestV2TrinoVariant> for CreatePipelineRequestV2 {
    fn from(value: CreatePipelineRequestV2TrinoVariant) -> Self {
        Self::Trino(value)
    }
}

impl From<CreatePipelineRequestV2FileRouterVariant> for CreatePipelineRequestV2 {
    fn from(value: CreatePipelineRequestV2FileRouterVariant) -> Self {
        Self::FileRouter(value)
    }
}

impl From<CreatePipelineRequestV2CopyVariant> for CreatePipelineRequestV2 {
    fn from(value: CreatePipelineRequestV2CopyVariant) -> Self {
        Self::Copy(value)
    }
}

impl From<CreatePipelineRequestV2s3CopyVariant> for CreatePipelineRequestV2 {
    fn from(value: CreatePipelineRequestV2s3CopyVariant) -> Self {
        Self::S3Copy(value)
    }
}

impl From<CreatePipelineRequestV2PageSplitterVariant> for CreatePipelineRequestV2 {
    fn from(value: CreatePipelineRequestV2PageSplitterVariant) -> Self {
        Self::PageSplitter(value)
    }
}

impl From<CreatePipelineRequestV2ContextEnricherVariant> for CreatePipelineRequestV2 {
    fn from(value: CreatePipelineRequestV2ContextEnricherVariant) -> Self {
        Self::ContextEnricher(value)
    }
}

impl From<CreatePipelineRequestV2gDriveVariant> for CreatePipelineRequestV2 {
    fn from(value: CreatePipelineRequestV2gDriveVariant) -> Self {
        Self::GDrive(value)
    }
}

impl From<CreatePipelineRequestV2InboundEmailVariant> for CreatePipelineRequestV2 {
    fn from(value: CreatePipelineRequestV2InboundEmailVariant) -> Self {
        Self::InboundEmail(value)
    }
}

impl From<CreatePipelineRequestV2OpenDataVariant> for CreatePipelineRequestV2 {
    fn from(value: CreatePipelineRequestV2OpenDataVariant) -> Self {
        Self::OpenData(value)
    }
}

impl From<CreatePipelineRequestV2SharePointVariant> for CreatePipelineRequestV2 {
    fn from(value: CreatePipelineRequestV2SharePointVariant) -> Self {
        Self::SharePoint(value)
    }
}

impl From<CreatePipelineRequestV2DecisionScanVariant> for CreatePipelineRequestV2 {
    fn from(value: CreatePipelineRequestV2DecisionScanVariant) -> Self {
        Self::DecisionScan(value)
    }
}

impl Serialize for CreatePipelineRequestV2 {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        match self {
            Self::FileSorter(value) => {
                codec::internally_tagged(serializer, "type", "file_sorter", value)
            }
            Self::Trino(value) => codec::internally_tagged(serializer, "type", "trino", value),
            Self::FileRouter(value) => {
                codec::internally_tagged(serializer, "type", "file_router", value)
            }
            Self::Copy(value) => codec::internally_tagged(serializer, "type", "copy", value),
            Self::S3Copy(value) => codec::internally_tagged(serializer, "type", "s3_copy", value),
            Self::PageSplitter(value) => {
                codec::internally_tagged(serializer, "type", "page_splitter", value)
            }
            Self::ContextEnricher(value) => {
                codec::internally_tagged(serializer, "type", "context_enricher", value)
            }
            Self::GDrive(value) => codec::internally_tagged(serializer, "type", "g_drive", value),
            Self::InboundEmail(value) => {
                codec::internally_tagged(serializer, "type", "inbound_email", value)
            }
            Self::OpenData(value) => {
                codec::internally_tagged(serializer, "type", "open_data", value)
            }
            Self::SharePoint(value) => {
                codec::internally_tagged(serializer, "type", "share_point", value)
            }
            Self::DecisionScan(value) => {
                codec::internally_tagged(serializer, "type", "decision_scan", value)
            }
            Self::Unknown(value) => value.serialize(serializer),
        }
    }
}

impl<'de> Deserialize<'de> for CreatePipelineRequestV2 {
    fn deserialize<D: Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        let (tag, value) = codec::split_tag(deserializer, "type")?;
        Ok(match tag.as_str() {
            "file_sorter" => Self::FileSorter(codec::from_value(value)?),
            "trino" => Self::Trino(codec::from_value(value)?),
            "file_router" => Self::FileRouter(codec::from_value(value)?),
            "copy" => Self::Copy(codec::from_value(value)?),
            "s3_copy" => Self::S3Copy(codec::from_value(value)?),
            "page_splitter" => Self::PageSplitter(codec::from_value(value)?),
            "context_enricher" => Self::ContextEnricher(codec::from_value(value)?),
            "g_drive" => Self::GDrive(codec::from_value(value)?),
            "inbound_email" => Self::InboundEmail(codec::from_value(value)?),
            "open_data" => Self::OpenData(codec::from_value(value)?),
            "share_point" => Self::SharePoint(codec::from_value(value)?),
            "decision_scan" => Self::DecisionScan(codec::from_value(value)?),
            _ => Self::Unknown(value),
        })
    }
}
