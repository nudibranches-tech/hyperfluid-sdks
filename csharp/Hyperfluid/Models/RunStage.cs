// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Where a run is, in the words the Change shows: Preparing workspace, Starting assistant, Writing
/// code, then pushing what it wrote.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<RunStage>))]
public readonly partial record struct RunStage(string Value) : IStringEnum<RunStage>
{
    /// <summary><c>preparing_workspace</c></summary>
    public static RunStage PreparingWorkspace { get; } = new("preparing_workspace");

    /// <summary><c>starting_assistant</c></summary>
    public static RunStage StartingAssistant { get; } = new("starting_assistant");

    /// <summary><c>writing_code</c></summary>
    public static RunStage WritingCode { get; } = new("writing_code");

    /// <summary><c>pushing</c></summary>
    public static RunStage Pushing { get; } = new("pushing");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "preparing_workspace" or "starting_assistant" or "writing_code" or "pushing";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>preparing_workspace</c></summary>
        public const string PreparingWorkspace = "preparing_workspace";

        /// <summary><c>starting_assistant</c></summary>
        public const string StartingAssistant = "starting_assistant";

        /// <summary><c>writing_code</c></summary>
        public const string WritingCode = "writing_code";

        /// <summary><c>pushing</c></summary>
        public const string Pushing = "pushing";
    }

    static RunStage IStringEnum<RunStage>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator RunStage(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
