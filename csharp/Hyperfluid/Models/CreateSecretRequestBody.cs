// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>CreateSecretRequestBody</c> object.</summary>
public sealed partial record CreateSecretRequestBody
{
    /// <summary>The <c>description</c> property.</summary>
    [JsonPropertyName("description")]
    public string? Description { get; init; }

    /// <summary>
    /// Hierarchical name, <c>/</c>-separated (<c>prod/db</c>). Max 255 characters and 10
    /// segments of at least 3 characters each.
    /// </summary>
    /// <remarks>
    /// With <c>scope: user</c> this is a **leaf**: the stored name becomes
    /// <c>users/&lt;your oidc sub&gt;/&lt;name&gt;</c>, so the budget left for it is 212
    /// characters and 8 segments. <c>users</c> is a reserved top-level segment and is
    /// refused in either scope. Every response echoes the full stored name.
    /// </remarks>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>The <c>scope</c> property.</summary>
    [JsonPropertyName("scope")]
    public SecretScope? Scope { get; init; }

    /// <summary>The <c>secret_type</c> property.</summary>
    [JsonPropertyName("secret_type")]
    public required SecretType SecretType { get; init; }

    /// <summary>The <c>tags</c> property.</summary>
    [JsonPropertyName("tags")]
    public IReadOnlyList<string>? Tags { get; init; }

    /// <summary>
    /// The value itself, in the shape <c>secret_type</c> calls for: a JSON string
    /// for <c>plaintext</c>, any JSON document for <c>json</c>, <c>{auths: {&lt;registry&gt;:
    /// {username, password, auth}}}</c> for <c>oci_registry_config</c>, and <c>{provider,
    /// token, username?, base_url?}</c> for <c>scm_credential</c>. A value of another
    /// shape is refused with a <c>400</c>. Not the <c>{type, value}</c> object the value
    /// endpoint answers with: that form is still accepted for <c>plaintext</c> and
    /// <c>json</c>, for clients written against it, and stored as the bare value.
    /// </summary>
    [JsonPropertyName("value")]
    public required JsonNode Value { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CreateSecretRequestBody? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Description, other.Description)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(Scope, other.Scope)
        && global::Hyperfluid.Equality.Equal(SecretType, other.SecretType)
        && global::Hyperfluid.Equality.Equal(Tags, other.Tags)
        && global::Hyperfluid.Equality.Equal(Value, other.Value)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Description));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(Scope));
        hash.Add(global::Hyperfluid.Equality.Hash(SecretType));
        hash.Add(global::Hyperfluid.Equality.Hash(Tags));
        hash.Add(global::Hyperfluid.Equality.Hash(Value));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
