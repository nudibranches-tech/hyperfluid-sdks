// this file is @generated
use super::action_parameter::ActionParameter;

/// A governed, parameterized write-back to an object type's backing Iceberg
/// table — the Kinetic layer's unit. Declares WHAT a write may do (target,
/// operation, parameter shape); executing it builds ONE constrained DML
/// statement run through the caller's JWT (Vauban/OPA + Trino authorize the
/// actual write, and it is recorded in query history). Never arbitrary DML.
#[derive(Clone, Debug, PartialEq)]
#[non_exhaustive]
pub struct ActionType {
    /// Stable machine name, unique per org. Immutable after creation (same
    /// rationale as [`ObjectType::api_name`]).
    pub api_name: String,

    pub created_at: chrono::DateTime<chrono::Utc>,

    pub creator_id: uuid::Uuid,

    pub description: Option<String>,

    pub display_name: String,

    pub id: uuid::Uuid,

    pub object_type_id: uuid::Uuid,

    /// One of [`ACTION_OPERATIONS`].
    pub operation: String,

    pub organization_id: uuid::Uuid,

    /// Decoded straight from the JSONB `parameters` column.
    pub parameters: Vec<ActionParameter>,

    pub updated_at: chrono::DateTime<chrono::Utc>,

    /// Properties this version of the SDK does not know, sent back as received.
    pub extra: serde_json::Map<String, serde_json::Value>,
}

impl ActionType {
    /// Creates a value from its required fields.
    #[must_use]
    pub fn new(
        api_name: impl Into<String>,
        created_at: chrono::DateTime<chrono::Utc>,
        creator_id: uuid::Uuid,
        display_name: impl Into<String>,
        id: uuid::Uuid,
        object_type_id: uuid::Uuid,
        operation: impl Into<String>,
        organization_id: uuid::Uuid,
        parameters: Vec<ActionParameter>,
        updated_at: chrono::DateTime<chrono::Utc>,
    ) -> Self {
        Self {
            api_name: api_name.into(),
            created_at,
            creator_id,
            description: None,
            display_name: display_name.into(),
            id,
            object_type_id,
            operation: operation.into(),
            organization_id,
            parameters,
            updated_at,
            extra: serde_json::Map::new(),
        }
    }
}

impl crate::models::codec::Decode for ActionType {
    fn decode(object: crate::models::codec::Object) -> Result<Self, serde_json::Error> {
        let mut fields = crate::models::codec::Fields::new(object);
        let field_0 = fields.required("api_name")?;
        let field_1 = fields.required("created_at")?;
        let field_2 = fields.required("creator_id")?;
        let field_3 = fields.optional("description")?;
        let field_4 = fields.required("display_name")?;
        let field_5 = fields.required("id")?;
        let field_6 = fields.required("object_type_id")?;
        let field_7 = fields.required("operation")?;
        let field_8 = fields.required("organization_id")?;
        let field_9 = fields.required("parameters")?;
        let field_10 = fields.required("updated_at")?;
        let rest = fields.rest()?;
        Ok(Self {
            api_name: field_0,
            created_at: field_1,
            creator_id: field_2,
            description: field_3,
            display_name: field_4,
            id: field_5,
            object_type_id: field_6,
            operation: field_7,
            organization_id: field_8,
            parameters: field_9,
            updated_at: field_10,
            extra: rest,
        })
    }
}

impl crate::models::codec::Encode for ActionType {
    fn encode(
        &self,
        out: &mut dyn crate::models::codec::Out,
    ) -> Result<(), crate::models::codec::Stop> {
        out.put("api_name", &self.api_name)?;
        out.put("created_at", &self.created_at)?;
        out.put("creator_id", &self.creator_id)?;
        crate::models::codec::put_some(out, "description", &self.description)?;
        out.put("display_name", &self.display_name)?;
        out.put("id", &self.id)?;
        out.put("object_type_id", &self.object_type_id)?;
        out.put("operation", &self.operation)?;
        out.put("organization_id", &self.organization_id)?;
        out.put("parameters", &self.parameters)?;
        out.put("updated_at", &self.updated_at)?;
        crate::models::codec::flatten(out, &self.extra)
    }
}

impl serde::Serialize for ActionType {
    fn serialize<S: serde::Serializer>(&self, serializer: S) -> Result<S::Ok, S::Error> {
        crate::models::codec::serialize(self, serializer)
    }
}

impl<'de> serde::Deserialize<'de> for ActionType {
    fn deserialize<D: serde::Deserializer<'de>>(deserializer: D) -> Result<Self, D::Error> {
        crate::models::codec::deserialize(deserializer)
    }
}
