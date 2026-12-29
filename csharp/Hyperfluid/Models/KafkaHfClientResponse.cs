// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>KafkaHfClientResponse</c> object.</summary>
public sealed partial record KafkaHfClientResponse
{
    /// <summary>The <c>created_at</c> property.</summary>
    [JsonPropertyName("created_at")]
    public required DateTimeOffset CreatedAt { get; init; }

    /// <summary>The <c>description</c> property.</summary>
    [JsonPropertyName("description")]
    public string? Description { get; init; }

    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public required Guid Id { get; init; }

    /// <summary>The <c>kafka_service_id</c> property.</summary>
    [JsonPropertyName("kafka_service_id")]
    public required Guid KafkaServiceId { get; init; }

    /// <summary>The <c>keycloak_client_id</c> property.</summary>
    [JsonPropertyName("keycloak_client_id")]
    public string? KeycloakClientId { get; init; }

    /// <summary>The <c>message</c> property.</summary>
    [JsonPropertyName("message")]
    public string? Message { get; init; }

    /// <summary>The <c>name</c> property.</summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>The <c>phase</c> property.</summary>
    [JsonPropertyName("phase")]
    public required KafkaHfPhase Phase { get; init; }

    /// <summary>The <c>principal</c> property.</summary>
    [JsonPropertyName("principal")]
    public string? Principal { get; init; }

    /// <summary>The <c>quotas</c> property.</summary>
    [JsonPropertyName("quotas")]
    public KafkaClientQuotasDto? Quotas { get; init; }

    /// <summary>The <c>registry_access</c> property.</summary>
    [JsonPropertyName("registry_access")]
    public KafkaRegistryAccessDto? RegistryAccess { get; init; }

    /// <summary>The <c>role</c> property.</summary>
    [JsonPropertyName("role")]
    public required KafkaClientRoleDto Role { get; init; }

    /// <summary>
    /// Whether <c>reveal</c> would show a secret now: the client is ready and its current secret
    /// version was not shown yet.
    /// </summary>
    [JsonPropertyName("secret_revealable")]
    public required bool SecretRevealable { get; init; }

    /// <summary>
    /// Raised each time the platform creates a new secret for the client.
    /// </summary>
    [JsonPropertyName("secret_version")]
    public required int SecretVersion { get; init; }

    /// <summary>The <c>updated_at</c> property.</summary>
    [JsonPropertyName("updated_at")]
    public required DateTimeOffset UpdatedAt { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(KafkaHfClientResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(CreatedAt, other.CreatedAt)
        && global::Hyperfluid.Equality.Equal(Description, other.Description)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(KafkaServiceId, other.KafkaServiceId)
        && global::Hyperfluid.Equality.Equal(KeycloakClientId, other.KeycloakClientId)
        && global::Hyperfluid.Equality.Equal(Message, other.Message)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(Phase, other.Phase)
        && global::Hyperfluid.Equality.Equal(Principal, other.Principal)
        && global::Hyperfluid.Equality.Equal(Quotas, other.Quotas)
        && global::Hyperfluid.Equality.Equal(RegistryAccess, other.RegistryAccess)
        && global::Hyperfluid.Equality.Equal(Role, other.Role)
        && global::Hyperfluid.Equality.Equal(SecretRevealable, other.SecretRevealable)
        && global::Hyperfluid.Equality.Equal(SecretVersion, other.SecretVersion)
        && global::Hyperfluid.Equality.Equal(UpdatedAt, other.UpdatedAt)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(CreatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Description));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(KafkaServiceId));
        hash.Add(global::Hyperfluid.Equality.Hash(KeycloakClientId));
        hash.Add(global::Hyperfluid.Equality.Hash(Message));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(Phase));
        hash.Add(global::Hyperfluid.Equality.Hash(Principal));
        hash.Add(global::Hyperfluid.Equality.Hash(Quotas));
        hash.Add(global::Hyperfluid.Equality.Hash(RegistryAccess));
        hash.Add(global::Hyperfluid.Equality.Hash(Role));
        hash.Add(global::Hyperfluid.Equality.Hash(SecretRevealable));
        hash.Add(global::Hyperfluid.Equality.Hash(SecretVersion));
        hash.Add(global::Hyperfluid.Equality.Hash(UpdatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
