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
/// A Build's capture as the Build shows it (<c>BuildView.capture</c>): "Capture · 8 renders · 1
/// finding", "Capture failed", or "Not captured · &lt;why&gt;".
/// </summary>
public sealed partial record CaptureSummary
{
    /// <summary>
    /// When the results were kept.
    /// </summary>
    [JsonPropertyName("captured_at")]
    public DateTimeOffset? CapturedAt { get; init; }

    /// <summary>
    /// Why it failed or was not taken, in words.
    /// </summary>
    [JsonPropertyName("error")]
    public string? Error { get; init; }

    /// <summary>
    /// Check findings over every render.
    /// </summary>
    [JsonPropertyName("findings")]
    public required int Findings { get; init; }

    /// <summary>The <c>mode</c> property.</summary>
    [JsonPropertyName("mode")]
    public required CaptureMode Mode { get; init; }

    /// <summary>
    /// Screen-states not rendered (no sign-in, no fixture, not found), each with its reason.
    /// </summary>
    [JsonPropertyName("not_captured")]
    public required int NotCaptured { get; init; }

    /// <summary>
    /// Renders taken.
    /// </summary>
    [JsonPropertyName("renders")]
    public required int Renders { get; init; }

    /// <summary>
    /// What the job said of itself (the commit status <c>yggdrasil/capture</c>).
    /// </summary>
    [JsonPropertyName("report")]
    public string? Report { get; init; }

    /// <summary>The <c>requested_at</c> property.</summary>
    [JsonPropertyName("requested_at")]
    public required DateTimeOffset RequestedAt { get; init; }

    /// <summary>
    /// Screens rendered.
    /// </summary>
    [JsonPropertyName("screens")]
    public required int Screens { get; init; }

    /// <summary>The <c>status</c> property.</summary>
    [JsonPropertyName("status")]
    public required CaptureStatus Status { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CaptureSummary? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(CapturedAt, other.CapturedAt)
        && global::Hyperfluid.Equality.Equal(Error, other.Error)
        && global::Hyperfluid.Equality.Equal(Findings, other.Findings)
        && global::Hyperfluid.Equality.Equal(Mode, other.Mode)
        && global::Hyperfluid.Equality.Equal(NotCaptured, other.NotCaptured)
        && global::Hyperfluid.Equality.Equal(Renders, other.Renders)
        && global::Hyperfluid.Equality.Equal(Report, other.Report)
        && global::Hyperfluid.Equality.Equal(RequestedAt, other.RequestedAt)
        && global::Hyperfluid.Equality.Equal(Screens, other.Screens)
        && global::Hyperfluid.Equality.Equal(Status, other.Status)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(CapturedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Error));
        hash.Add(global::Hyperfluid.Equality.Hash(Findings));
        hash.Add(global::Hyperfluid.Equality.Hash(Mode));
        hash.Add(global::Hyperfluid.Equality.Hash(NotCaptured));
        hash.Add(global::Hyperfluid.Equality.Hash(Renders));
        hash.Add(global::Hyperfluid.Equality.Hash(Report));
        hash.Add(global::Hyperfluid.Equality.Hash(RequestedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Screens));
        hash.Add(global::Hyperfluid.Equality.Hash(Status));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
