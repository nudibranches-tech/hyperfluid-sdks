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
/// A dashboard-level filter (issue #2948). Its value is substituted into
/// widget SQL wherever <c>{{name}}</c> appears; substitution happens client-side
/// with typed escaping, and Bifrost's SELECT-only validator is the security
/// backstop (a value that tries to inject non-SELECT is rejected at execution).
/// </summary>
public sealed partial record DashboardVariable
{
    /// <summary>
    /// Default value (string form; date_range is "start,end").
    /// </summary>
    [JsonPropertyName("default")]
    public string? Default { get; init; }

    /// <summary>
    /// Human label for the filter bar.
    /// </summary>
    [JsonPropertyName("label")]
    public string? Label { get; init; }

    /// <summary>
    /// Placeholder name; <c>{{name}}</c> in widget SQL is replaced by the value.
    /// </summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>
    /// For <c>select</c>: a SELECT returning one column of options.
    /// </summary>
    [JsonPropertyName("options_sql")]
    public string? OptionsSql { get; init; }

    /// <summary>
    /// "text" | "number" | "date" | "date_range" | "select".
    /// </summary>
    [JsonPropertyName("var_type")]
    public required string VarType { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(DashboardVariable? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Default, other.Default)
        && global::Hyperfluid.Equality.Equal(Label, other.Label)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(OptionsSql, other.OptionsSql)
        && global::Hyperfluid.Equality.Equal(VarType, other.VarType)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Default));
        hash.Add(global::Hyperfluid.Equality.Hash(Label));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(OptionsSql));
        hash.Add(global::Hyperfluid.Equality.Hash(VarType));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
