// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>UpdateSecretRequestBody</c> object.</summary>
public sealed partial record UpdateSecretRequestBody
{
    /// <summary>
    /// <c>null</c> clears the description; absent keeps the current value.
    /// </summary>
    [JsonPropertyName("description")]
    public string? Description { get; init; }

    /// <summary>
    /// Rotate the token of an <c>scm_credential</c> secret and keep everything else
    /// it holds (provider, username, instance URL, environment). Write-only:
    /// the browser never reads the stored credential back, so a rotation does
    /// not need to rebuild the object it replaces. Mutually exclusive with
    /// <c>value</c>, accepted alone, and only for <c>scm_credential</c> secrets. 1 to
    /// 4096 bytes with no whitespace or control characters.
    /// </summary>
    [JsonPropertyName("scm_token")]
    public string? ScmToken { get; init; }

    /// <summary>The <c>tags</c> property.</summary>
    [JsonPropertyName("tags")]
    public IReadOnlyList<string>? Tags { get; init; }

    /// <summary>
    /// A new value, in the shape the secret's type calls for (see the create
    /// request); a value of another shape is refused with a <c>400</c>.
    /// </summary>
    [JsonPropertyName("value")]
    public JsonNode? Value { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(UpdateSecretRequestBody? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Description, other.Description)
        && global::Hyperfluid.Equality.Equal(ScmToken, other.ScmToken)
        && global::Hyperfluid.Equality.Equal(Tags, other.Tags)
        && global::Hyperfluid.Equality.Equal(Value, other.Value)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Description));
        hash.Add(global::Hyperfluid.Equality.Hash(ScmToken));
        hash.Add(global::Hyperfluid.Equality.Hash(Tags));
        hash.Add(global::Hyperfluid.Equality.Hash(Value));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
