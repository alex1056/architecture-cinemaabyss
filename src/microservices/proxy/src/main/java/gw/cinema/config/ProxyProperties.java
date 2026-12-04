package gw.cinema.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
@ConfigurationProperties(prefix = "proxy")
public class ProxyProperties {

    private int migrationPercent;
    private boolean featureFlag;
    private List<Target> targets = new ArrayList<>();

    public Integer getMigrationPercent() {
        return migrationPercent;
    }

    public void setMigrationPercent(int migrationPercent) {
        this.migrationPercent = migrationPercent;
    }

    public boolean isFeatureFlag() {
        return featureFlag;
    }

    public void setFeatureFlag(boolean featureFlag) {
        this.featureFlag = featureFlag;
    }

    public List<Target> getTargets() {
        return targets;
    }

    public void setTargets(List<Target> targets) {
        this.targets = targets;
    }

    public static class Target {
        private String id;
        private String url;
        private int weight;

        public String getId() { return id; }
        public void setId(String id) { this.id = id; }

        public String getUrl() { return url; }
        public void setUrl(String url) { this.url = url; }

        public int getWeight() { return weight; }
        public void setWeight(int weight) { this.weight = weight; }
    }
}
