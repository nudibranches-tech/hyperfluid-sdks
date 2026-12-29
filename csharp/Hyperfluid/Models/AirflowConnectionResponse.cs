// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>AirflowConnectionResponse</c> object.</summary>
public sealed partial record AirflowConnectionResponse
{
    /// <summary>The <c>airflow_name</c> property.</summary>
    [JsonPropertyName("airflow_name")]
    public required string AirflowName { get; init; }

    /// <summary>
    /// Name of the <c>HFBucket</c> a <c>Bucket</c> connection targets, and nothing else
    /// about it.
    /// </summary>
    [JsonPropertyName("bucket_ref")]
    public string? BucketRef { get; init; }

    /// <summary>
    /// The Trino catalog this connection opens against. Present only for a
    /// <c>Trino</c> connection, where it is always set (it is required for the
    /// type).
    /// </summary>
    [JsonPropertyName("catalog")]
    public string? Catalog { get; init; }

    /// <summary>The <c>collision</c> property.</summary>
    [JsonPropertyName("collision")]
    public required bool Collision { get; init; }

    /// <summary>The <c>collision_existing_connection_type</c> property.</summary>
    [JsonPropertyName("collision_existing_connection_type")]
    public string? CollisionExistingConnectionType { get; init; }

    /// <summary>The <c>conditions</c> property.</summary>
    [JsonPropertyName("conditions")]
    public required IReadOnlyList<AirflowConnectionConditionResponse> Conditions { get; init; }

    /// <summary>The <c>conn_id</c> property.</summary>
    [JsonPropertyName("conn_id")]
    public required string ConnId { get; init; }

    /// <summary>The <c>connection_type</c> property.</summary>
    [JsonPropertyName("connection_type")]
    public required string ConnectionType { get; init; }

    /// <summary>
    /// Whether Airflow's own <c>POST /connections/test</c> can say anything true
    /// about this connection's type.
    /// </summary>
    [JsonPropertyName("connectivity_testable")]
    public required bool ConnectivityTestable { get; init; }

    /// <summary>The <c>created_at</c> property.</summary>
    [JsonPropertyName("created_at")]
    public string? CreatedAt { get; init; }

    /// <summary>
    /// Unique id of this connection. It is not the environment's id.
    /// </summary>
    [JsonPropertyName("id")]
    public string? Id { get; init; }

    /// <summary>The <c>last_connection_test</c> property.</summary>
    [JsonPropertyName("last_connection_test")]
    public string? LastConnectionTest { get; init; }

    /// <summary>The <c>last_connection_test_at</c> property.</summary>
    [JsonPropertyName("last_connection_test_at")]
    public string? LastConnectionTestAt { get; init; }

    /// <summary>The <c>last_drift_check_at</c> property.</summary>
    [JsonPropertyName("last_drift_check_at")]
    public string? LastDriftCheckAt { get; init; }

    /// <summary>The <c>managed_postgresql_ref</c> property.</summary>
    [JsonPropertyName("managed_postgresql_ref")]
    public string? ManagedPostgresqlRef { get; init; }

    /// <summary>The <c>name</c> property.</summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>
    /// The level the user PINNED, absent when they said nothing.
    /// </summary>
    [JsonPropertyName("permission_level")]
    public string? PermissionLevel { get; init; }

    /// <summary>
    /// Whether <c>permission_level</c> means anything for this connection's type.
    /// </summary>
    [JsonPropertyName("permission_level_applies")]
    public required bool PermissionLevelApplies { get; init; }

    /// <summary>The <c>phase</c> property.</summary>
    [JsonPropertyName("phase")]
    public required string Phase { get; init; }

    /// <summary>
    /// The level actually in force: the pin above, or the platform's default
    /// when there is none.
    /// </summary>
    [JsonPropertyName("resolved_permission_level")]
    public required string ResolvedPermissionLevel { get; init; }

    /// <summary>The <c>source_applied</c> property.</summary>
    [JsonPropertyName("source_applied")]
    public bool? SourceApplied { get; init; }

    /// <summary>
    /// <c>status.observedGeneration == metadata.generation</c>. Without it a spec
    /// the platform has not looked at yet and one it has looked at and cannot
    /// satisfy render identically, and the console cannot tell the user which
    /// of the two it is looking at.
    /// </summary>
    [JsonPropertyName("spec_observed")]
    public required bool SpecObserved { get; init; }

    /// <summary>
    /// Present only while this exact collision can be explicitly authorized.
    /// </summary>
    [JsonPropertyName("takeover_challenge")]
    public Guid? TakeoverChallenge { get; init; }

    /// <summary>
    /// Name of the Trino <c>DataDock</c> a <c>Trino</c> connection targets, and nothing
    /// else about it.
    /// </summary>
    [JsonPropertyName("trino_ref")]
    public string? TrinoRef { get; init; }

    /// <summary>The <c>updated_at</c> property.</summary>
    [JsonPropertyName("updated_at")]
    public string? UpdatedAt { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(AirflowConnectionResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(AirflowName, other.AirflowName)
        && global::Hyperfluid.Equality.Equal(BucketRef, other.BucketRef)
        && global::Hyperfluid.Equality.Equal(Catalog, other.Catalog)
        && global::Hyperfluid.Equality.Equal(Collision, other.Collision)
        && global::Hyperfluid.Equality.Equal(CollisionExistingConnectionType, other.CollisionExistingConnectionType)
        && global::Hyperfluid.Equality.Equal(Conditions, other.Conditions)
        && global::Hyperfluid.Equality.Equal(ConnId, other.ConnId)
        && global::Hyperfluid.Equality.Equal(ConnectionType, other.ConnectionType)
        && global::Hyperfluid.Equality.Equal(ConnectivityTestable, other.ConnectivityTestable)
        && global::Hyperfluid.Equality.Equal(CreatedAt, other.CreatedAt)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(LastConnectionTest, other.LastConnectionTest)
        && global::Hyperfluid.Equality.Equal(LastConnectionTestAt, other.LastConnectionTestAt)
        && global::Hyperfluid.Equality.Equal(LastDriftCheckAt, other.LastDriftCheckAt)
        && global::Hyperfluid.Equality.Equal(ManagedPostgresqlRef, other.ManagedPostgresqlRef)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(PermissionLevel, other.PermissionLevel)
        && global::Hyperfluid.Equality.Equal(PermissionLevelApplies, other.PermissionLevelApplies)
        && global::Hyperfluid.Equality.Equal(Phase, other.Phase)
        && global::Hyperfluid.Equality.Equal(ResolvedPermissionLevel, other.ResolvedPermissionLevel)
        && global::Hyperfluid.Equality.Equal(SourceApplied, other.SourceApplied)
        && global::Hyperfluid.Equality.Equal(SpecObserved, other.SpecObserved)
        && global::Hyperfluid.Equality.Equal(TakeoverChallenge, other.TakeoverChallenge)
        && global::Hyperfluid.Equality.Equal(TrinoRef, other.TrinoRef)
        && global::Hyperfluid.Equality.Equal(UpdatedAt, other.UpdatedAt)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(AirflowName));
        hash.Add(global::Hyperfluid.Equality.Hash(BucketRef));
        hash.Add(global::Hyperfluid.Equality.Hash(Catalog));
        hash.Add(global::Hyperfluid.Equality.Hash(Collision));
        hash.Add(global::Hyperfluid.Equality.Hash(CollisionExistingConnectionType));
        hash.Add(global::Hyperfluid.Equality.Hash(Conditions));
        hash.Add(global::Hyperfluid.Equality.Hash(ConnId));
        hash.Add(global::Hyperfluid.Equality.Hash(ConnectionType));
        hash.Add(global::Hyperfluid.Equality.Hash(ConnectivityTestable));
        hash.Add(global::Hyperfluid.Equality.Hash(CreatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(LastConnectionTest));
        hash.Add(global::Hyperfluid.Equality.Hash(LastConnectionTestAt));
        hash.Add(global::Hyperfluid.Equality.Hash(LastDriftCheckAt));
        hash.Add(global::Hyperfluid.Equality.Hash(ManagedPostgresqlRef));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(PermissionLevel));
        hash.Add(global::Hyperfluid.Equality.Hash(PermissionLevelApplies));
        hash.Add(global::Hyperfluid.Equality.Hash(Phase));
        hash.Add(global::Hyperfluid.Equality.Hash(ResolvedPermissionLevel));
        hash.Add(global::Hyperfluid.Equality.Hash(SourceApplied));
        hash.Add(global::Hyperfluid.Equality.Hash(SpecObserved));
        hash.Add(global::Hyperfluid.Equality.Hash(TakeoverChallenge));
        hash.Add(global::Hyperfluid.Equality.Hash(TrinoRef));
        hash.Add(global::Hyperfluid.Equality.Hash(UpdatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
