// this file is @generated
use super::{
    harbor_budget_view::HarborBudgetView, storage_limit_cell::StorageLimitCell,
    volume_product::VolumeProduct,
};

/// The matrix of one organization.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct StorageLimitMatrix {
    /// Every backend a row is shown for, in order: the cluster's backends,
    /// then any other backend a limit or a volume names.
    pub backends: Vec<String>,

    pub cells: Vec<StorageLimitCell>,

    /// One entry per budgeted harbor.
    pub harbors: Vec<HarborBudgetView>,

    pub organization_id: uuid::Uuid,

    /// The products counted in storage limits.
    pub products: Vec<VolumeProduct>,

    /// GiB of volumes whose backend is not resolved yet (a legacy class, or a
    /// row the operator has not registered). They count in every level that
    /// names no backend.
    pub unplaced_gib: i64,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl StorageLimitMatrix {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        backends: Vec<String>,
        cells: Vec<StorageLimitCell>,
        harbors: Vec<HarborBudgetView>,
        organization_id: uuid::Uuid,
        products: Vec<VolumeProduct>,
        unplaced_gib: i64,
    ) -> Self {
        Self {
            backends,
            cells,
            harbors,
            organization_id,
            products,
            unplaced_gib,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for StorageLimitMatrix {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("backends")?;
        let field_1 = fields.required("cells")?;
        let field_2 = fields.required("harbors")?;
        let field_3 = fields.required("organization_id")?;
        let field_4 = fields.required("products")?;
        let field_5 = fields.required("unplaced_gib")?;
        let rest = fields.rest()?;
        Ok(Self {
            backends: field_0,
            cells: field_1,
            harbors: field_2,
            organization_id: field_3,
            products: field_4,
            unplaced_gib: field_5,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for StorageLimitMatrix {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("backends", &self.backends)?;
        out.put("cells", &self.cells)?;
        out.put("harbors", &self.harbors)?;
        out.put("organization_id", &self.organization_id)?;
        out.put("products", &self.products)?;
        out.put("unplaced_gib", &self.unplaced_gib)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for StorageLimitMatrix {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for StorageLimitMatrix {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
