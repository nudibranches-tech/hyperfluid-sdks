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
/// A tool invocation: read / edit / write / bash / grep / glob / list / ...
/// </summary>
public sealed partial record MessagePartToolVariant
{
    /// <summary>
    /// opencode tool-call id (<c>call_...</c>, <c>part.callID</c>). Lets a pending
    /// interactive request (e.g. the <c>question</c> tool) be matched back to
    /// the message part it came from, so the UI can render the prompt
    /// inline in the thread.
    /// </summary>
    [JsonPropertyName("call_id")]
    public string? CallId { get; init; }

    /// <summary>
    /// opencode part id (<c>prt_...</c>); see <c>Text::id</c>.
    /// </summary>
    [JsonPropertyName("id")]
    public string? Id { get; init; }

    /// <summary>
    /// Tool input args, verbatim (e.g. <c>{ "filePath": "src/main.rs" }</c>).
    /// </summary>
    [JsonPropertyName("input")]
    public required IReadOnlyDictionary<string, JsonNode> Input { get; init; }

    /// <summary>The <c>kind</c> property.</summary>
    [JsonPropertyName("kind")]
    public string Kind { get; init; } = "tool";

    /// <summary>
    /// Tool output text, truncated to keep payloads sane.
    /// </summary>
    [JsonPropertyName("output")]
    public required string Output { get; init; }

    /// <summary>
    /// pending | running | completed | error
    /// </summary>
    [JsonPropertyName("status")]
    public required string Status { get; init; }

    /// <summary>
    /// One line saying what the call does (the command, the file, the
    /// pattern), for a row's label.
    /// </summary>
    [JsonPropertyName("summary")]
    public string? Summary { get; init; }

    /// <summary>
    /// Human title opencode renders (e.g. "Read README.md").
    /// </summary>
    [JsonPropertyName("title")]
    public required string Title { get; init; }

    /// <summary>
    /// Tool name (e.g. "read", "edit", "bash").
    /// </summary>
    [JsonPropertyName("tool")]
    public required string Tool { get; init; }

    /// <summary>
    /// What the tool does, whatever the engine names it: <c>shell</c>, <c>read</c>,
    /// <c>edit</c>, <c>write</c>, <c>grep</c>, <c>glob</c>, <c>fetch</c>, <c>search</c>, <c>subagent</c>,
    /// <c>question</c>, <c>skill</c>, <c>execute</c> or <c>other</c>. Absent on engines that
    /// do not say; the UI then reads <c>tool</c>.
    /// </summary>
    [JsonPropertyName("tool_kind")]
    public string? ToolKind { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(MessagePartToolVariant? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(CallId, other.CallId)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(Input, other.Input)
        && global::Hyperfluid.Equality.Equal(Kind, other.Kind)
        && global::Hyperfluid.Equality.Equal(Output, other.Output)
        && global::Hyperfluid.Equality.Equal(Status, other.Status)
        && global::Hyperfluid.Equality.Equal(Summary, other.Summary)
        && global::Hyperfluid.Equality.Equal(Title, other.Title)
        && global::Hyperfluid.Equality.Equal(Tool, other.Tool)
        && global::Hyperfluid.Equality.Equal(ToolKind, other.ToolKind)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(CallId));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(Input));
        hash.Add(global::Hyperfluid.Equality.Hash(Kind));
        hash.Add(global::Hyperfluid.Equality.Hash(Output));
        hash.Add(global::Hyperfluid.Equality.Hash(Status));
        hash.Add(global::Hyperfluid.Equality.Hash(Summary));
        hash.Add(global::Hyperfluid.Equality.Hash(Title));
        hash.Add(global::Hyperfluid.Equality.Hash(Tool));
        hash.Add(global::Hyperfluid.Equality.Hash(ToolKind));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
