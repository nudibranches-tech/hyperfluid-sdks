// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>ServiceAccount</c> object.</summary>
public sealed partial record ServiceAccount
{
    /// <summary>The <c>created_at</c> property.</summary>
    [JsonPropertyName("created_at")]
    public required DateTimeOffset CreatedAt { get; init; }

    /// <summary>The <c>description</c> property.</summary>
    [JsonPropertyName("description")]
    public string? Description { get; init; }

    /// <summary>
    /// <c>false</c> means the account cannot obtain new tokens.
    /// </summary>
    [JsonPropertyName("enabled")]
    public required bool Enabled { get; init; }

    /// <summary>
    /// The client id the service account signs in with.
    /// </summary>
    [JsonPropertyName("iam_sa_client_id")]
    public required string IamSaClientId { get; init; }

    /// <summary>
    /// The secret path in the secret store for the service account credentials.
    /// </summary>
    [JsonPropertyName("iam_sa_credentials_path")]
    public required string IamSaCredentialsPath { get; init; }

    /// <summary>
    /// Internal id of the service account's client. It is NOT the client id.
    /// </summary>
    [JsonPropertyName("iam_sa_id")]
    public required Guid IamSaId { get; init; }

    /// <summary>
    /// Identity subject of the service account: the <c>sub</c> claim of its tokens. Absent for a public
    /// client, and until the platform has recorded it.
    /// </summary>
    [JsonPropertyName("iam_sa_subject")]
    public Guid? IamSaSubject { get; init; }

    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public required Guid Id { get; init; }

    /// <summary>The <c>managed_by_resource_id</c> property.</summary>
    [JsonPropertyName("managed_by_resource_id")]
    public Guid? ManagedByResourceId { get; init; }

    /// <summary>
    /// <c>ResourceType</c> key of the owning resource
    /// (<c>backup_target</c> | <c>registry</c> | <c>airflow</c> | <c>data_dock</c>), <c>null</c> when
    /// customer-owned.
    /// </summary>
    [JsonPropertyName("managed_by_resource_type")]
    public string? ManagedByResourceType { get; init; }

    /// <summary>The <c>name</c> property.</summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>The <c>organization_id</c> property.</summary>
    [JsonPropertyName("organization_id")]
    public required Guid OrganizationId { get; init; }

    /// <summary>
    /// Whether the service account's client is public (it has no secret).
    /// </summary>
    [JsonPropertyName("public_client")]
    public required bool PublicClient { get; init; }

    /// <summary>The <c>updated_at</c> property.</summary>
    [JsonPropertyName("updated_at")]
    public required DateTimeOffset UpdatedAt { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ServiceAccount? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(CreatedAt, other.CreatedAt)
        && global::Hyperfluid.Equality.Equal(Description, other.Description)
        && global::Hyperfluid.Equality.Equal(Enabled, other.Enabled)
        && global::Hyperfluid.Equality.Equal(IamSaClientId, other.IamSaClientId)
        && global::Hyperfluid.Equality.Equal(IamSaCredentialsPath, other.IamSaCredentialsPath)
        && global::Hyperfluid.Equality.Equal(IamSaId, other.IamSaId)
        && global::Hyperfluid.Equality.Equal(IamSaSubject, other.IamSaSubject)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(ManagedByResourceId, other.ManagedByResourceId)
        && global::Hyperfluid.Equality.Equal(ManagedByResourceType, other.ManagedByResourceType)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(OrganizationId, other.OrganizationId)
        && global::Hyperfluid.Equality.Equal(PublicClient, other.PublicClient)
        && global::Hyperfluid.Equality.Equal(UpdatedAt, other.UpdatedAt)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(CreatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Description));
        hash.Add(global::Hyperfluid.Equality.Hash(Enabled));
        hash.Add(global::Hyperfluid.Equality.Hash(IamSaClientId));
        hash.Add(global::Hyperfluid.Equality.Hash(IamSaCredentialsPath));
        hash.Add(global::Hyperfluid.Equality.Hash(IamSaId));
        hash.Add(global::Hyperfluid.Equality.Hash(IamSaSubject));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(ManagedByResourceId));
        hash.Add(global::Hyperfluid.Equality.Hash(ManagedByResourceType));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(OrganizationId));
        hash.Add(global::Hyperfluid.Equality.Hash(PublicClient));
        hash.Add(global::Hyperfluid.Equality.Hash(UpdatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
