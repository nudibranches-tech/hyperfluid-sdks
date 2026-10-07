// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>SqlCopilotResponse</c> object.</summary>
public sealed partial record SqlCopilotResponse
{
    /// <summary>
    /// Model that produced the SQL.
    /// </summary>
    [JsonPropertyName("model")]
    public required string Model { get; init; }

    /// <summary>
    /// Copilot commentary shown alongside the result (assumptions, caveats).
    /// </summary>
    [JsonPropertyName("notes")]
    public string? Notes { get; init; }

    /// <summary>
    /// No SELECT-only restriction — unlike the dashboards copilot, Tiny
    /// Query is a general SQL IDE (the scheduled-queries feature is built
    /// around INSERT/CTAS rollups), and running the result is still a
    /// separate, explicit action.
    /// </summary>
    [JsonPropertyName("sql")]
    public required string Sql { get; init; }

    /// <summary>
    /// Leading-keyword classification of <c>sql</c> (SELECT/INSERT/CTAS/DDL/
    /// DELETE/UPDATE/OTHER, see <c>detect_statement_type</c>) — lets the frontend
    /// hold the review popover open and flag non-SELECT output instead of
    /// silently dropping it into the editor.
    /// </summary>
    [JsonPropertyName("statement_type")]
    public required string StatementType { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(SqlCopilotResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Model, other.Model)
        && global::Hyperfluid.Equality.Equal(Notes, other.Notes)
        && global::Hyperfluid.Equality.Equal(Sql, other.Sql)
        && global::Hyperfluid.Equality.Equal(StatementType, other.StatementType)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Model));
        hash.Add(global::Hyperfluid.Equality.Hash(Notes));
        hash.Add(global::Hyperfluid.Equality.Hash(Sql));
        hash.Add(global::Hyperfluid.Equality.Hash(StatementType));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
