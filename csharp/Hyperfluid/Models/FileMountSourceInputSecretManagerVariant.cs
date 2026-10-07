// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Reference to a platform secret by name. Resolved at reconcile time and
/// dropped at <c>mount_path</c> inside the container.
/// </summary>
public sealed partial record FileMountSourceInputSecretManagerVariant
{
    /// <summary>The <c>secret_name</c> property.</summary>
    [JsonPropertyName("secret_name")]
    public required string SecretName { get; init; }

    /// <summary>The <c>type</c> property.</summary>
    [JsonPropertyName("type")]
    public string Type { get; init; } = "SecretManager";

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(FileMountSourceInputSecretManagerVariant? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(SecretName, other.SecretName)
        && global::Hyperfluid.Equality.Equal(Type, other.Type)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(SecretName));
        hash.Add(global::Hyperfluid.Equality.Hash(Type));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
