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
/// The current standing permission policy of a workstation's opencode agent,
/// read from <c>~/.config/opencode/opencode.json</c> via opencode's own config API.
/// </summary>
public sealed partial record PermissionPolicyView
{
    /// <summary>
    /// True when the global policy is the bare string <c>"allow"</c> — every tool
    /// runs without a prompt. When true, <c>tools</c> is empty.
    /// </summary>
    [JsonPropertyName("allow_all")]
    public required bool AllowAll { get; init; }

    /// <summary>The <c>preset</c> property.</summary>
    [JsonPropertyName("preset")]
    public required PolicyPreset Preset { get; init; }

    /// <summary>
    /// Per-tool actions for the known tool set, sorted by tool name. Empty when
    /// <c>allow_all</c> is true.
    /// </summary>
    [JsonPropertyName("tools")]
    public required IReadOnlyList<ToolPermission> Tools { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(PermissionPolicyView? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(AllowAll, other.AllowAll)
        && global::Hyperfluid.Equality.Equal(Preset, other.Preset)
        && global::Hyperfluid.Equality.Equal(Tools, other.Tools)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(AllowAll));
        hash.Add(global::Hyperfluid.Equality.Hash(Preset));
        hash.Add(global::Hyperfluid.Equality.Hash(Tools));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
