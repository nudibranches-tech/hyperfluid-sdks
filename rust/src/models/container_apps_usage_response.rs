// this file is @generated
use super::container_app_usage_dto::ContainerAppUsageDto;

/// Usage of every container app of an environment over a range.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ContainerAppsUsageResponse {
    /// One entry per app of the environment, in the order of the app list.
    /// An app with no sample in the range (stopped, never started, or
    /// metrics not collected yet) is present with empty series.
    pub apps: Vec<ContainerAppUsageDto>,

    pub harbor_id: uuid::Uuid,

    /// Wire form of the range (`"24h"`, …).
    pub range: String,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ContainerAppsUsageResponse {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        apps: Vec<ContainerAppUsageDto>,
        harbor_id: uuid::Uuid,
        range: impl Into<String>,
    ) -> Self {
        Self {
            apps,
            harbor_id,
            range: range.into(),
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ContainerAppsUsageResponse {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("apps")?;
        let field_1 = fields.required("harbor_id")?;
        let field_2 = fields.required("range")?;
        let rest = fields.rest()?;
        Ok(Self {
            apps: field_0,
            harbor_id: field_1,
            range: field_2,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ContainerAppsUsageResponse {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("apps", &self.apps)?;
        out.put("harbor_id", &self.harbor_id)?;
        out.put("range", &self.range)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ContainerAppsUsageResponse {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ContainerAppsUsageResponse {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
