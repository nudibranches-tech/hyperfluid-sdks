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
/// Request body for PATCH /organizations/{org_id}/pipelines/{pipeline_id}
/// </summary>
public sealed partial record UpdatePipelineRequest
{
    /// <summary>
    /// Wall-clock budget for one run, in minutes (1..=1440), or <c>null</c> to hand
    /// the budget back to the schedule — three times its interval, clamped into
    /// 15 minutes ..= 6 hours.
    /// </summary>
    /// <remarks>
    /// Applied as stated rather than as a patch, like <c>suspend</c> beside it: this
    /// is the value the pipeline should end up with. An omitted field therefore
    /// means "automatic", which is what every pipeline had before the column
    /// existed, so a caller written against the older shape is unaffected.
    /// </remarks>
    [JsonPropertyName("max_duration_minutes")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<int?>))]
    public MaybeUnset<int?> MaxDurationMinutes { get; init; }

    /// <summary>
    /// When true the underlying CronJob is suspended (no new runs will be scheduled).
    /// </summary>
    [JsonPropertyName("suspend")]
    public required bool Suspend { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(UpdatePipelineRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(MaxDurationMinutes, other.MaxDurationMinutes)
        && global::Hyperfluid.Equality.Equal(Suspend, other.Suspend)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(MaxDurationMinutes));
        hash.Add(global::Hyperfluid.Equality.Hash(Suspend));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
