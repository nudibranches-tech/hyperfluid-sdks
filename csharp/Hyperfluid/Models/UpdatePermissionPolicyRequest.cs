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
/// Update the standing permission policy. Either pass a <c>preset</c> (applied as a
/// whole, <c>tools</c> ignored) or an explicit per-tool <c>tools</c> list. <c>Custom</c> is not
/// a valid input preset — send <c>tools</c> instead.
/// </summary>
public sealed partial record UpdatePermissionPolicyRequest
{
    /// <summary>The <c>preset</c> property.</summary>
    [JsonPropertyName("preset")]
    public PolicyPreset? Preset { get; init; }

    /// <summary>
    /// Explicit per-tool policy. Used when <c>preset</c> is absent.
    /// </summary>
    [JsonPropertyName("tools")]
    public IReadOnlyList<ToolPermission>? Tools { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(UpdatePermissionPolicyRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Preset, other.Preset)
        && global::Hyperfluid.Equality.Equal(Tools, other.Tools)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Preset));
        hash.Add(global::Hyperfluid.Equality.Hash(Tools));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
