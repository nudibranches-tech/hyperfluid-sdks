// this file is @generated

/// One placement a tenant may choose.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct PlacementGroupOption {
    /// Written by the platform administrator, shown as is. Absent for the
    /// shared pool.
    pub description: Option<String>,

    /// Written by the platform administrator. Absent for the shared pool,
    /// whose name the console takes from its translations.
    pub display_name: Option<String>,

    /// The id a create or an edit sends as `placement_group`; `shared-pool`
    /// for the shared pool.
    pub id: String,

    /// What a new workload of the asked product gets when the tenant chooses
    /// nothing. Always `false` without a product.
    pub is_default: bool,

    /// Machines a workload placed there can land on. Machines shared with another group and closed
    /// machines are left out.
    pub machine_count: i32,

    /// Whether this option is the built-in shared pool.
    pub shared_pool: bool,

    /// Distinct zones among those machines.
    pub zone_count: i32,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl PlacementGroupOption {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        id: impl Into<String>,
        is_default: bool,
        machine_count: i32,
        shared_pool: bool,
        zone_count: i32,
    ) -> Self {
        Self {
            description: None,
            display_name: None,
            id: id.into(),
            is_default,
            machine_count,
            shared_pool,
            zone_count,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for PlacementGroupOption {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.optional("description")?;
        let field_1 = fields.optional("display_name")?;
        let field_2 = fields.required("id")?;
        let field_3 = fields.required("is_default")?;
        let field_4 = fields.required("machine_count")?;
        let field_5 = fields.required("shared_pool")?;
        let field_6 = fields.required("zone_count")?;
        let rest = fields.rest()?;
        Ok(Self {
            description: field_0,
            display_name: field_1,
            id: field_2,
            is_default: field_3,
            machine_count: field_4,
            shared_pool: field_5,
            zone_count: field_6,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for PlacementGroupOption {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        crate::models::codec::put_some(out, "description", &self.description)?;
        crate::models::codec::put_some(out, "display_name", &self.display_name)?;
        out.put("id", &self.id)?;
        out.put("is_default", &self.is_default)?;
        out.put("machine_count", &self.machine_count)?;
        out.put("shared_pool", &self.shared_pool)?;
        out.put("zone_count", &self.zone_count)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for PlacementGroupOption {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for PlacementGroupOption {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
