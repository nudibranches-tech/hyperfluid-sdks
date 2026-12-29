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
/// What a server offers to the organization's agents. Neither field set means
/// no tool.
/// </summary>
public sealed partial record McpServerChoices
{
    /// <summary>
    /// Every approved tool, those approved later too. Not together with <c>tools</c>.
    /// </summary>
    [JsonPropertyName("all_approved_tools")]
    public bool? AllApprovedTools { get; init; }

    /// <summary>The <c>limits</c> property.</summary>
    [JsonPropertyName("limits")]
    public McpLimits? Limits { get; init; }

    /// <summary>
    /// Names of approved tools.
    /// </summary>
    [JsonPropertyName("tools")]
    public IReadOnlyList<string>? Tools { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(McpServerChoices? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(AllApprovedTools, other.AllApprovedTools)
        && global::Hyperfluid.Equality.Equal(Limits, other.Limits)
        && global::Hyperfluid.Equality.Equal(Tools, other.Tools)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(AllApprovedTools));
        hash.Add(global::Hyperfluid.Equality.Hash(Limits));
        hash.Add(global::Hyperfluid.Equality.Hash(Tools));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
