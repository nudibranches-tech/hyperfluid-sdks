// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One step of a long action, in the order the work takes them.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<ProgressStep>))]
public readonly partial record struct ProgressStep(string Value) : IStringEnum<ProgressStep>
{
    /// <summary><c>checking</c></summary>
    public static ProgressStep Checking { get; } = new("checking");

    /// <summary><c>team</c></summary>
    public static ProgressStep Team { get; } = new("team");

    /// <summary><c>repository</c></summary>
    public static ProgressStep Repository { get; } = new("repository");

    /// <summary><c>starting_files</c></summary>
    public static ProgressStep StartingFiles { get; } = new("starting_files");

    /// <summary><c>first_version</c></summary>
    public static ProgressStep FirstVersion { get; } = new("first_version");

    /// <summary><c>plan</c></summary>
    public static ProgressStep Plan { get; } = new("plan");

    /// <summary><c>builder</c></summary>
    public static ProgressStep Builder { get; } = new("builder");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown =>
        Value is "checking" or "team" or "repository" or "starting_files" or "first_version" or "plan" or "builder";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>checking</c></summary>
        public const string Checking = "checking";

        /// <summary><c>team</c></summary>
        public const string Team = "team";

        /// <summary><c>repository</c></summary>
        public const string Repository = "repository";

        /// <summary><c>starting_files</c></summary>
        public const string StartingFiles = "starting_files";

        /// <summary><c>first_version</c></summary>
        public const string FirstVersion = "first_version";

        /// <summary><c>plan</c></summary>
        public const string Plan = "plan";

        /// <summary><c>builder</c></summary>
        public const string Builder = "builder";
    }

    static ProgressStep IStringEnum<ProgressStep>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator ProgressStep(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
