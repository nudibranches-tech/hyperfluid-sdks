// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>DataDock</c> object.</summary>
public sealed partial record DataDock
{
    /// <summary>The <c>catalog</c> property.</summary>
    [JsonPropertyName("catalog")]
    public TrinoMetadata? Catalog { get; init; }

    /// <summary>The <c>description</c> property.</summary>
    [JsonPropertyName("description")]
    public required string Description { get; init; }

    /// <summary>The <c>harbor_id</c> property.</summary>
    [JsonPropertyName("harbor_id")]
    public required Guid HarborId { get; init; }

    /// <summary>The <c>host</c> property.</summary>
    [JsonPropertyName("host")]
    public required string Host { get; init; }

    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public required Guid Id { get; init; }

    /// <summary>
    /// internal_host and internal_port composes the address to reach the data dock from inside the cluster.
    /// This is mainly used for introspection
    /// </summary>
    [JsonPropertyName("internal_host")]
    public string? InternalHost { get; init; }

    /// <summary>The <c>internal_port</c> property.</summary>
    [JsonPropertyName("internal_port")]
    public int? InternalPort { get; init; }

    /// <summary>The <c>kind</c> property.</summary>
    [JsonPropertyName("kind")]
    public required DataDockKind Kind { get; init; }

    /// <summary>
    /// JWT <c>sub</c> of the dock's maintenance service account — the identity
    /// Iceberg table maintenance authenticates as, and nothing else does.
    /// </summary>
    /// <remarks>
    /// The <c>sub</c> rather than the client id because that is what Trino makes the
    /// principal, so it is what OPA matches on <c>input.context.identity.user</c>
    /// and what a resource-group selector on <c>user</c> can name. <c>None</c> until the
    /// operator has reconciled the dock since the identity was introduced.
    /// </remarks>
    [JsonPropertyName("maintenance_identity_subject")]
    public string? MaintenanceIdentitySubject { get; init; }

    /// <summary>The <c>name</c> property.</summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>The <c>opa_uri</c> property.</summary>
    [JsonPropertyName("opa_uri")]
    public string? OpaUri { get; init; }

    /// <summary>
    /// JWT <c>sub</c> of the dock's <c>&lt;dock&gt;-trino-oauth-sa</c>, written by the operator.
    /// </summary>
    [JsonPropertyName("operator_identity_subject")]
    public string? OperatorIdentitySubject { get; init; }

    /// <summary>
    /// This is i16 to match the sqlx type for port but this should never be negative (constraints are already in place in the db)
    /// </summary>
    [JsonPropertyName("port")]
    public required int Port { get; init; }

    /// <summary>The <c>refresh_interval</c> property.</summary>
    [JsonPropertyName("refresh_interval")]
    public required int RefreshInterval { get; init; }

    /// <summary>The <c>refreshed_at</c> property.</summary>
    [JsonPropertyName("refreshed_at")]
    public DateTimeOffset? RefreshedAt { get; init; }

    /// <summary>The <c>service_account_id</c> property.</summary>
    [JsonPropertyName("service_account_id")]
    public required string ServiceAccountId { get; init; }

    /// <summary>The <c>service_account_secret</c> property.</summary>
    [JsonPropertyName("service_account_secret")]
    public required string ServiceAccountSecret { get; init; }

    /// <summary>The <c>slug</c> property.</summary>
    [JsonPropertyName("slug")]
    public required string Slug { get; init; }

    /// <summary>The <c>status</c> property.</summary>
    [JsonPropertyName("status")]
    public required DataDockStatus Status { get; init; }

    /// <summary>
    /// token issuer endpoint is the url to get
    /// the token related to the service account
    /// </summary>
    [JsonPropertyName("token_issuer_endpoint")]
    public required string TokenIssuerEndpoint { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(DataDock? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Catalog, other.Catalog)
        && global::Hyperfluid.Equality.Equal(Description, other.Description)
        && global::Hyperfluid.Equality.Equal(HarborId, other.HarborId)
        && global::Hyperfluid.Equality.Equal(Host, other.Host)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(InternalHost, other.InternalHost)
        && global::Hyperfluid.Equality.Equal(InternalPort, other.InternalPort)
        && global::Hyperfluid.Equality.Equal(Kind, other.Kind)
        && global::Hyperfluid.Equality.Equal(MaintenanceIdentitySubject, other.MaintenanceIdentitySubject)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(OpaUri, other.OpaUri)
        && global::Hyperfluid.Equality.Equal(OperatorIdentitySubject, other.OperatorIdentitySubject)
        && global::Hyperfluid.Equality.Equal(Port, other.Port)
        && global::Hyperfluid.Equality.Equal(RefreshInterval, other.RefreshInterval)
        && global::Hyperfluid.Equality.Equal(RefreshedAt, other.RefreshedAt)
        && global::Hyperfluid.Equality.Equal(ServiceAccountId, other.ServiceAccountId)
        && global::Hyperfluid.Equality.Equal(ServiceAccountSecret, other.ServiceAccountSecret)
        && global::Hyperfluid.Equality.Equal(Slug, other.Slug)
        && global::Hyperfluid.Equality.Equal(Status, other.Status)
        && global::Hyperfluid.Equality.Equal(TokenIssuerEndpoint, other.TokenIssuerEndpoint)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Catalog));
        hash.Add(global::Hyperfluid.Equality.Hash(Description));
        hash.Add(global::Hyperfluid.Equality.Hash(HarborId));
        hash.Add(global::Hyperfluid.Equality.Hash(Host));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(InternalHost));
        hash.Add(global::Hyperfluid.Equality.Hash(InternalPort));
        hash.Add(global::Hyperfluid.Equality.Hash(Kind));
        hash.Add(global::Hyperfluid.Equality.Hash(MaintenanceIdentitySubject));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(OpaUri));
        hash.Add(global::Hyperfluid.Equality.Hash(OperatorIdentitySubject));
        hash.Add(global::Hyperfluid.Equality.Hash(Port));
        hash.Add(global::Hyperfluid.Equality.Hash(RefreshInterval));
        hash.Add(global::Hyperfluid.Equality.Hash(RefreshedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(ServiceAccountId));
        hash.Add(global::Hyperfluid.Equality.Hash(ServiceAccountSecret));
        hash.Add(global::Hyperfluid.Equality.Hash(Slug));
        hash.Add(global::Hyperfluid.Equality.Hash(Status));
        hash.Add(global::Hyperfluid.Equality.Hash(TokenIssuerEndpoint));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
