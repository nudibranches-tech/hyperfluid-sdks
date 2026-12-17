// this file is @generated
use serde::{Deserialize, Deserializer, Serialize, Serializer};

use super::{
    update_pipeline_config_request_connector_ingest_variant::UpdatePipelineConfigRequestConnectorIngestVariant,
    update_pipeline_config_request_context_enricher_variant::UpdatePipelineConfigRequestContextEnricherVariant,
    update_pipeline_config_request_decision_scan_variant::UpdatePipelineConfigRequestDecisionScanVariant,
    update_pipeline_config_request_file_sorter_variant::UpdatePipelineConfigRequestFileSorterVariant,
    update_pipeline_config_request_g_drive_variant::UpdatePipelineConfigRequestGDriveVariant,
    update_pipeline_config_request_inbound_email_variant::UpdatePipelineConfigRequestInboundEmailVariant,
    update_pipeline_config_request_open_data_variant::UpdatePipelineConfigRequestOpenDataVariant,
    update_pipeline_config_request_page_splitter_variant::UpdatePipelineConfigRequestPageSplitterVariant,
    update_pipeline_config_request_s3_copy_variant::UpdatePipelineConfigRequestS3CopyVariant,
    update_pipeline_config_request_schedule_variant::UpdatePipelineConfigRequestScheduleVariant,
    update_pipeline_config_request_share_point_variant::UpdatePipelineConfigRequestSharePointVariant,
    update_pipeline_config_request_trino_variant::UpdatePipelineConfigRequestTrinoVariant,
};
use crate::models::codec;

/// Discriminated union for pipeline *config update* requests: one variant per
/// pipeline shape, plus `schedule` for the edit every pipeline accepts.
///
/// A body states the settings the pipeline should end up with, not a patch.
/// The exceptions are credentials (left blank, a stored one is kept) and
/// `schedule` (omitted, the current one is kept). Name and environment never
/// change, nor does the one-off/recurring kind of the schedule.
///
/// Variants are told apart by `type`.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub enum UpdatePipelineConfigRequest {
    SharePoint(UpdatePipelineConfigRequestSharePointVariant),
    GDrive(UpdatePipelineConfigRequestGDriveVariant),
    Trino(UpdatePipelineConfigRequestTrinoVariant),
    FileSorter(UpdatePipelineConfigRequestFileSorterVariant),
    S3Copy(UpdatePipelineConfigRequestS3CopyVariant),
    PageSplitter(UpdatePipelineConfigRequestPageSplitterVariant),
    ContextEnricher(UpdatePipelineConfigRequestContextEnricherVariant),
    DecisionScan(UpdatePipelineConfigRequestDecisionScanVariant),
    InboundEmail(UpdatePipelineConfigRequestInboundEmailVariant),
    OpenData(UpdatePipelineConfigRequestOpenDataVariant),
    ConnectorIngest(UpdatePipelineConfigRequestConnectorIngestVariant),
    Schedule(UpdatePipelineConfigRequestScheduleVariant),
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
            Self::Trino(_) => Some("trino"),
            Self::FileSorter(_) => Some("file_sorter"),
            Self::S3Copy(_) => Some("s3_copy"),
            Self::PageSplitter(_) => Some("page_splitter"),
            Self::ContextEnricher(_) => Some("context_enricher"),
            Self::DecisionScan(_) => Some("decision_scan"),
            Self::InboundEmail(_) => Some("inbound_email"),
            Self::OpenData(_) => Some("open_data"),
            Self::ConnectorIngest(_) => Some("connector_ingest"),
            Self::Schedule(_) => Some("schedule"),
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

impl From<UpdatePipelineConfigRequestTrinoVariant> for UpdatePipelineConfigRequest {
    fn from(value: UpdatePipelineConfigRequestTrinoVariant) -> Self {
        Self::Trino(value)
    }
}

impl From<UpdatePipelineConfigRequestFileSorterVariant> for UpdatePipelineConfigRequest {
    fn from(value: UpdatePipelineConfigRequestFileSorterVariant) -> Self {
        Self::FileSorter(value)
    }
}

impl From<UpdatePipelineConfigRequestS3CopyVariant> for UpdatePipelineConfigRequest {
    fn from(value: UpdatePipelineConfigRequestS3CopyVariant) -> Self {
        Self::S3Copy(value)
    }
}

impl From<UpdatePipelineConfigRequestPageSplitterVariant> for UpdatePipelineConfigRequest {
    fn from(value: UpdatePipelineConfigRequestPageSplitterVariant) -> Self {
        Self::PageSplitter(value)
    }
}

impl From<UpdatePipelineConfigRequestContextEnricherVariant> for UpdatePipelineConfigRequest {
    fn from(value: UpdatePipelineConfigRequestContextEnricherVariant) -> Self {
        Self::ContextEnricher(value)
    }
}

impl From<UpdatePipelineConfigRequestDecisionScanVariant> for UpdatePipelineConfigRequest {
    fn from(value: UpdatePipelineConfigRequestDecisionScanVariant) -> Self {
        Self::DecisionScan(value)
    }
}

impl From<UpdatePipelineConfigRequestInboundEmailVariant> for UpdatePipelineConfigRequest {
    fn from(value: UpdatePipelineConfigRequestInboundEmailVariant) -> Self {
        Self::InboundEmail(value)
    }
}

impl From<UpdatePipelineConfigRequestOpenDataVariant> for UpdatePipelineConfigRequest {
    fn from(value: UpdatePipelineConfigRequestOpenDataVariant) -> Self {
        Self::OpenData(value)
    }
}

impl From<UpdatePipelineConfigRequestConnectorIngestVariant> for UpdatePipelineConfigRequest {
    fn from(value: UpdatePipelineConfigRequestConnectorIngestVariant) -> Self {
        Self::ConnectorIngest(value)
    }
}

impl From<UpdatePipelineConfigRequestScheduleVariant> for UpdatePipelineConfigRequest {
    fn from(value: UpdatePipelineConfigRequestScheduleVariant) -> Self {
        Self::Schedule(value)
    }
}

impl Serialize for UpdatePipelineConfigRequest {
    fn serialize<S: Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        match self {
            Self::SharePoint(value) => {
                codec::internally_tagged(serializer, "type", "share_point", value)
            }
            Self::GDrive(value) => codec::internally_tagged(serializer, "type", "g_drive", value),
            Self::Trino(value) => codec::internally_tagged(serializer, "type", "trino", value),
            Self::FileSorter(value) => {
                codec::internally_tagged(serializer, "type", "file_sorter", value)
            }
            Self::S3Copy(value) => codec::internally_tagged(serializer, "type", "s3_copy", value),
            Self::PageSplitter(value) => {
                codec::internally_tagged(serializer, "type", "page_splitter", value)
            }
            Self::ContextEnricher(value) => {
                codec::internally_tagged(serializer, "type", "context_enricher", value)
            }
            Self::DecisionScan(value) => {
                codec::internally_tagged(serializer, "type", "decision_scan", value)
            }
            Self::InboundEmail(value) => {
                codec::internally_tagged(serializer, "type", "inbound_email", value)
            }
            Self::OpenData(value) => {
                codec::internally_tagged(serializer, "type", "open_data", value)
            }
            Self::ConnectorIngest(value) => {
                codec::internally_tagged(serializer, "type", "connector_ingest", value)
            }
            Self::Schedule(value) => {
                codec::internally_tagged(serializer, "type", "schedule", value)
            }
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
            "trino" => Self::Trino(codec::from_value(value)?),
            "file_sorter" => Self::FileSorter(codec::from_value(value)?),
            "s3_copy" => Self::S3Copy(codec::from_value(value)?),
            "page_splitter" => Self::PageSplitter(codec::from_value(value)?),
            "context_enricher" => Self::ContextEnricher(codec::from_value(value)?),
            "decision_scan" => Self::DecisionScan(codec::from_value(value)?),
            "inbound_email" => Self::InboundEmail(codec::from_value(value)?),
            "open_data" => Self::OpenData(codec::from_value(value)?),
            "connector_ingest" => Self::ConnectorIngest(codec::from_value(value)?),
            "schedule" => Self::Schedule(codec::from_value(value)?),
            _ => Self::Unknown(value),
        })
    }
}
