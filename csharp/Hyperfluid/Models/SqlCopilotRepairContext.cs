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
/// Carries a previously-generated SQL statement back to the model along with
/// why it didn't validate, so the copilot can fix it instead of starting
/// over. Constructed by the handler (not the frontend) when a first
/// generation fails <c>TinyQueryService::validate_sql</c> — there is no
/// user-facing "fix it" trigger yet, unlike the dashboards copilot's repair
/// mode, but the shape mirrors it so one is a small addition later.
/// </summary>
public sealed partial record SqlCopilotRepairContext
{
    /// <summary>The <c>error</c> property.</summary>
    [JsonPropertyName("error")]
    public required string Error { get; init; }

    /// <summary>The <c>sql</c> property.</summary>
    [JsonPropertyName("sql")]
    public required string Sql { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(SqlCopilotRepairContext? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Error, other.Error)
        && global::Hyperfluid.Equality.Equal(Sql, other.Sql)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Error));
        hash.Add(global::Hyperfluid.Equality.Hash(Sql));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
