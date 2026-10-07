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
    /// <remarks>
    /// The endpoint, the access key id and the region of the scoped identity
    /// behind it are deliberately absent: they are <c>PlatformS3Identity</c>
    /// internals, and the frozen contract §7 keeps host- and login-shaped
    /// fields out of the projection precisely so that a read of the console API
    /// can never assemble half a credential.
    /// </remarks>
    [JsonPropertyName("bucket_ref")]
    public string? BucketRef { get; init; }

    /// <summary>
    /// The Trino catalog this connection opens against. Present only for a
    /// <c>Trino</c> connection, where it is always set (it is required for the
    /// type).
    /// </summary>
    /// <remarks>
    /// Projected after reading §7's actual list — "environment UID, ownership
    /// nonce, collision observation digest, secret references, secret
    /// IDs/names, host, port, schema, login, password, URI, raw <c>extra</c>" — and
    /// it is none of them. It is not the row's <c>schema</c> column either: that is
    /// Airflow's default-schema field, which the reconciler writes as <c>None</c>
    /// for this type. What it is is the second half of the target the USER
    /// named, sitting beside <c>trino_ref</c> for the same reason §7 admits the
    /// "target display name": a console that could not read it back could not
    /// render the edit form for a connection it just created, and would have to
    /// ask the user to retype the catalog to change the dock.
    /// </remarks>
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
    /// about this connection's type (D8).
    /// </summary>
    /// <remarks>
    /// <c>false</c> for a bucket connection, permanently and on every environment:
    /// the AWS provider tests <c>sts:GetCallerIdentity</c> and discards the endpoint
    /// override while doing it, so it would report <c>Failed</c> for a bucket a DAG
    /// reads and writes perfectly well. The reconciler does not ask, which is
    /// why <c>last_connection_test</c> above stays empty — and a console that read
    /// that emptiness as "never tried" would offer an action that can only
    /// disappoint. Sourced from <c>AirflowConnectionType</c>'s own predicate so the
    /// rule has one home.
    /// </remarks>
    [JsonPropertyName("connectivity_testable")]
    public required bool ConnectivityTestable { get; init; }

    /// <summary>The <c>created_at</c> property.</summary>
    [JsonPropertyName("created_at")]
    public string? CreatedAt { get; init; }

    /// <summary>
    /// Kubernetes UID of this CR only. It is not the environment UID.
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
    /// <remarks>
    /// Absent is not "viewer": the two are distinguishable on purpose (the
    /// platform default is resolved on every reconcile and never written into
    /// the spec), so the console can say "the platform's default" rather than
    /// claiming a choice the user never made. What that default currently
    /// resolves to is <c>resolved_permission_level</c> below.
    /// </remarks>
    [JsonPropertyName("permission_level")]
    public string? PermissionLevel { get; init; }

    /// <summary>
    /// Whether <c>permission_level</c> means anything for this connection's type
    /// (D2).
    /// </summary>
    /// <remarks>
    /// <c>false</c> for a Trino connection, permanently: it carries the
    /// environment's own service account, whose grants are the customer's to
    /// assign, so the platform grants the connection no authority for a level
    /// to scale — the API refuses a level on this type with a <c>400</c> and the
    /// reconciler refuses the spec with <c>PermissionLevelNotApplicable</c>. When
    /// this is <c>false</c>, <c>resolved_permission_level</c> below describes nothing the
    /// platform granted and must not be rendered. Sourced from a total match on
    /// the type, so a fourth type has to answer the question.
    /// </remarks>
    [JsonPropertyName("permission_level_applies")]
    public required bool PermissionLevelApplies { get; init; }

    /// <summary>The <c>phase</c> property.</summary>
    [JsonPropertyName("phase")]
    public required string Phase { get; init; }

    /// <summary>
    /// The level actually in force: the pin above, or the platform's default
    /// when there is none.
    /// </summary>
    /// <remarks>
    /// <para>
    /// Resolved through <c>PermissionLevel</c>'s own <c>Default</c>, which is the same
    /// <c>unwrap_or_default()</c> both sources apply at reconcile time — a second
    /// literal here would let the console display one level while the platform
    /// granted another.
    /// </para>
    /// <para>
    /// Only meaningful where the knob applies: read
    /// <c>permission_level_applies</c> above first. For a type the platform grants
    /// no authority to, this field describes nothing — it is kept non-optional
    /// because it predates that type and every existing client requires it.
    /// </para>
    /// </remarks>
    [JsonPropertyName("resolved_permission_level")]
    public required string ResolvedPermissionLevel { get; init; }

    /// <summary>The <c>source_applied</c> property.</summary>
    [JsonPropertyName("source_applied")]
    public bool? SourceApplied { get; init; }

    /// <summary>
    /// <c>status.observedGeneration == metadata.generation</c>. Without it a spec
    /// the operator has not looked at yet and one it has looked at and cannot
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
    /// <remarks>
    /// The dock's address is what is missing here, deliberately: it is
    /// resolved at reconcile time from the dock's own resource, and the frozen
    /// contract §7 keeps <c>host</c>, <c>port</c> and <c>URI</c> out of this response. The
    /// name is the whole of what the declaration says, and it is the same
    /// value a <c>PATCH</c> sends back to retarget.
    /// </remarks>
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
