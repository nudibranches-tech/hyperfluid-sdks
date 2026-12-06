// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// What happened to the run.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<LogInvestigationAction>))]
public readonly partial record struct LogInvestigationAction(string Value) : IStringEnum<LogInvestigationAction>
{
    /// <summary><c>created</c></summary>
    public static LogInvestigationAction Created { get; } = new("created");

    /// <summary><c>stopped</c></summary>
    public static LogInvestigationAction Stopped { get; } = new("stopped");

    /// <summary><c>finished</c></summary>
    public static LogInvestigationAction Finished { get; } = new("finished");

    /// <summary><c>deleted</c></summary>
    public static LogInvestigationAction Deleted { get; } = new("deleted");

    /// <summary><c>purged</c></summary>
    public static LogInvestigationAction Purged { get; } = new("purged");

    /// <summary><c>model_call</c></summary>
    public static LogInvestigationAction ModelCall { get; } = new("model_call");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "created" or "stopped" or "finished" or "deleted" or "purged" or "model_call";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>created</c></summary>
        public const string Created = "created";

        /// <summary><c>stopped</c></summary>
        public const string Stopped = "stopped";

        /// <summary><c>finished</c></summary>
        public const string Finished = "finished";

        /// <summary><c>deleted</c></summary>
        public const string Deleted = "deleted";

        /// <summary><c>purged</c></summary>
        public const string Purged = "purged";

        /// <summary><c>model_call</c></summary>
        public const string ModelCall = "model_call";
    }

    static LogInvestigationAction IStringEnum<LogInvestigationAction>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator LogInvestigationAction(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
